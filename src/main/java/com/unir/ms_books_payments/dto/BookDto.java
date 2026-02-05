package com.unir.ms_books_payments.dto;

public class BookDto {
    private Long id;
    private String title;
    private String author;
    private String publicDate;
    private String category;
    private String isbn;
    private Double score;
    private Boolean visible;
    private Double price;
    private Integer stock;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }

    public String getPublicDate() { return publicDate; }
    public void setPublicDate(String publicDate) { this.publicDate = publicDate; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public String getIsbn() { return isbn; }
    public void setIsbn(String isbn) { this.isbn = isbn; }

    public Double getScore() { return score; }
    public void setScore(Double score) { this.score = score; }

    public Integer getStock() { return stock; }
    public void setStock(Integer stock) { this.stock = stock; }

    public Double getPrice() { return price; }
    public void setPrice(Double price) { this.price = price; }

    public boolean isVisible() { return visible; }
    public void setVisible(boolean visible) { this.visible = visible; }
    
}
