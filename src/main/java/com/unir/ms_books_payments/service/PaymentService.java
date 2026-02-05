package com.unir.ms_books_payments.service;

import com.unir.ms_books_payments.dominio.Payment;
import com.unir.ms_books_payments.dto.BookDto;
import com.unir.ms_books_payments.dto.PaymentRequestDto;
import com.unir.ms_books_payments.dto.PaymentResponseDto;
import com.unir.ms_books_payments.repository.PaymentRepository;
import org.springframework.stereotype.Service;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.web.client.RestTemplate;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
public class PaymentService {
    private final PaymentRepository repository;
    private final RestTemplate restTemplate;

    public PaymentService(PaymentRepository repository, RestTemplate restTemplate) {
        this.repository = repository;
        this.restTemplate = restTemplate;
    }

    public Optional<Payment> getPaymentById(Long id) {
        return repository.findById(id);
    }

    public List<Payment> getAllPayments() {
        return repository.findAll();
    }

    public PaymentResponseDto getPaymentDetails(Long id) {
        Payment payment = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Pago no encontrado"));

        PaymentResponseDto response = new PaymentResponseDto();
        response.setPaymentId(payment.getId());
        response.setTotal(payment.getTotal());
        response.setStatus(payment.getStatus());

        List<BookDto> detailedBooks = new ArrayList<>();
        
        for (Long bookId : payment.getBookIds()) {
            try {
                String url = "http://ms-books-catalogue/books/" + bookId;
                BookDto book = restTemplate.getForObject(url, BookDto.class);
                
                if (book != null) {
                    detailedBooks.add(book);
                }
            } catch (Exception e) {
                System.err.println("Error al recuperar detalle del libro " + bookId + ": " + e.getMessage());
            }
        }

        response.setBooks(detailedBooks);
        return response;
    }

    public Payment createPayment(PaymentRequestDto request) {
        BigDecimal total = BigDecimal.ZERO;

        List <BookDto> validateBooks = new ArrayList<>();

        for (Long bookId : request.getBookIds()) {
            String url = "http://ms-books-catalogue/books/" + bookId;
            
            try {
                BookDto book = restTemplate.getForObject(url, BookDto.class);

                if (book != null && book.isVisible() && book.getStock() != null && book.getStock() > 0) {
    
                    total = total.add(book.getPrice() != null ? BigDecimal.valueOf(book.getPrice()) : BigDecimal.ZERO);
                    validateBooks.add(book);

                } else if (book != null && (book.getStock() == null || book.getStock() <= 0)) {
                    throw new RuntimeException("El libro con ID " + bookId + " no tiene stock suficiente.");
                } else {
                    throw new RuntimeException("El libro con ID " + bookId + " no está disponible o no es visible.");
                }
            } catch (Exception e) {
                throw new RuntimeException("Error al validar libro " + bookId + ": " + e.getMessage());
            }
        }

        Payment payment = new Payment();
        payment.setBookIds(request.getBookIds());
        payment.setTotal(total);
        payment.setPaymentMethod(request.getPaymentMethod());
        payment.setStatus("COMPLETED");

        Payment savedPayment = repository.save(payment);

        Map<Long, Integer> stockTemporal = new HashMap<>();

        for (BookDto book : validateBooks){
            try {
                Long id = book.getId();
                int stockActual = stockTemporal.getOrDefault(id, book.getStock());
                int newStock = stockActual - 1;

                stockTemporal.put(id, newStock);

                String updateUrl = "http://ms-books-catalogue/books/" + id;
                String jsonPatch = "{\"stock\": " + newStock + "}";

                HttpHeaders headers = new HttpHeaders();
                headers.setContentType(MediaType.valueOf("application/merge-patch+json"));
                HttpEntity<String> entity = new HttpEntity<>(jsonPatch, headers);

                restTemplate.exchange(updateUrl, HttpMethod.PATCH, entity, String.class);

                System.out.println("PATCH enviado: Libro " + id + " nuevo stock -> " + newStock);
            } catch (Exception e) {
                System.err.println("No se pudo actualizar stock del libro " + book.getId() + ": " + e.getMessage());
            }
        }

        return savedPayment;
    }

}
