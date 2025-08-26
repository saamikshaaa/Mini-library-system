    /*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ca1;

import java.io.Serializable;

/**
 *
* @author Samiksha vishnuprasad, DIT/FT/2A/02, P2436625
 */

public class Book implements Serializable {
    
    private static final long serialVersionUID = 1L;
 
    // Private instance variables (attributes of a book)
    private String title;       // Title of the book
    private String author;      // Author of the book
    private String isbn;        // ISBN number (unique identifier for books)
    private double price;       // Price of the book
    private String category;    // Category or genre of the book (e.g., Fiction, History)
    private boolean isAvailable; // Whether the book is available for loan (true = available)
 
    // Constructor to initialize a new Book object with values
    public Book(String title, String author, String isbn, double price, String category, boolean isAvailable) {
        this.title = title;
        this.author = author;
        this.isbn = isbn;
        this.price = price;
        this.category = category;
        this.isAvailable = isAvailable;
    }
 
    // Getter method to return the title of the book
    public String getTitle() {
        return title;
    }
    
    public String getIsbn() {
        return isbn;
    }
    
    public String getCategory(){
        return category;
    }
 
    // Getter method to return the author of the book
    public String getAuthor() {
        return author;
    }
 
    // Getter method to check if the book is available
    public boolean isAvailable() {
        return isAvailable;
    }
 
    // Getter method to return the price of the book
    public double getPrice() {
        return price;
    }
    
    // setter method to change availability of book
    public void setAvailable(boolean available) {
        this.isAvailable = available;
    }
}

