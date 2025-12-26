package com.example.library.model;

public class Book {
    // Atribut buku
    private int id;
    private String isbn;
    private String title;
    private String author;
    private int stock;

    // Constructor
    public Book(int id, String isbn, String title, String author, int stock) {
        this.id = id;         // set id
        this.isbn = isbn;     // set isbn
        this.title = title;   // set title
        this.author = author; // set author
        this.stock = stock;   // set stock
    }

    // Getter
    public int getId() { return id; }
    public String getIsbn() { return isbn; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public int getStock() { return stock; }

    // Setter
    public void setIsbn(String isbn) { this.isbn = isbn; }
    public void setTitle(String title) { this.title = title; }
    public void setAuthor(String author) { this.author = author; }
    public void setStock(int stock) { this.stock = stock; }

    @Override
    public String toString() {
        return "Book{id=" + id + ", isbn='" + isbn + "', title='" + title +
                "', author='" + author + "', stock=" + stock + "}";
    }
}
