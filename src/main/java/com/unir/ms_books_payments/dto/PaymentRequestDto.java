package com.unir.ms_books_payments.dto;

import java.util.List;

public class PaymentRequestDto {
    private List<Long> bookIds;
    private String paymentMethod;

    public List<Long> getBookIds() {
        return bookIds;
    }

    public void setBookIds(List<Long> bookIds) {
        this.bookIds = bookIds;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

}
