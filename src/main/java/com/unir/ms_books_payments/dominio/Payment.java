package com.unir.ms_books_payments.dominio;
import jakarta.persistence.*;

import java.math.BigDecimal;
import java.util.List;




@Entity
@Table(name ="payments")
public class Payment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable (
        name = "payment_books",
        joinColumns = @JoinColumn(name = "payment_id")
    )
    @Column(name = "book_id")
    private List<Long> bookIds;

    @Column(nullable = false)
    private BigDecimal total;
    @Column(nullable = false)
    private String paymentMethod;
    @Column(nullable = false)
    private String status;

    public Payment(){

    }

    public Payment (Long id, List<Long> bookIds, BigDecimal total, String paymentMethod, String status){
        this.id = id;
        this.bookIds = bookIds;
        this.total = total;
        this.paymentMethod = paymentMethod;
        this.status = status;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public List<Long> getBookIds() {
        return bookIds;
    }

    public void setBookIds(List<Long> bookIds) {
        this.bookIds = bookIds;
    }

    public BigDecimal getTotal() {
        return total;
    }

    public void setTotal(BigDecimal total) {
        this.total = total;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }


}
