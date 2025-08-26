/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ca1;

import java.awt.Font;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;

/**
 *
* @author Samiksha vishnuprasad, DIT/FT/2A/02, P2436625
 */

public class BookManagement {
 
    private Book[] books;
 
    private int bookCount;
 
    public BookManagement() {
 
        books = new Book[50];
        bookCount = 5;
 
        books[0] = new Book("The Hobbit", "J.R.R. Tolkien", "9780547928227", 19.99, "Fantasy", true);
        books[1] = new Book("1984", "George Orwell", "9780451524935", 15.50, "Dystopian", false);
        books[2] = new Book("Pride and Prejudice", "Jane Austen", "9781503290563", 10.00, "Romance", true);
        books[3] = new Book("The Catcher in the Rye", "J.D. Salinger", "9780316769488", 12.25, "Classic", true);
        books[4] = new Book("To Kill a Mockingbird", "Harper Lee", "9780446310789", 14.75, "Classic", false);
    }
 
    // student management (get books from library)
    public Book[] getBooks() {
        return books;   // returning the book array
    }
 
    // Option 1: Display all books + adv
    public void displayAllBooks() {
        // Create a text area to display the output in a scrollable, multi-line format
        JTextArea textArea = new JTextArea();

        // Set a monospaced font so the columns align properly
        textArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        textArea.setEditable(false); // Make the text area read-only

        // Use StringBuilder to build the text content for the table
        StringBuilder sb = new StringBuilder();

        // Add a title to the output
        sb.append("All Books in Library:\n\n");

        // Add table headers with column spacing using format specifiers
        sb.append(String.format("%-5s %-30s %-20s %-12s\n", "No.", "Title", "Author", "Available"));

        // Add a separator line for better readability
        sb.append("--------------------------------------------------------------\n");

        // Loop through the books array and add each book's details in tabular format
        for (int i = 0; i < bookCount; i++) {
 
            Book b = books[i]; // Get the current book object
 
            // Add a formatted row with book number, title, author, and availability (Yes/No)
            sb.append(String.format(
                    "%-5d %-30s %-20s %-12s\n",
                    i + 1, // Book number (starts from 1)
                    b.getTitle(), // Book title
                    b.getAuthor(), // Book author
                    b.isAvailable() ? "Yes" : "No" // Availability as Yes or No
            ));
        }
 
        // Set the built string as the content of the text area
        textArea.setText(sb.toString());

        // Show the text area in a scrollable message dialog box
        JOptionPane.showMessageDialog(
                null,
                new JScrollPane(textArea), // Make sure it's scrollable
                "Books List", // Dialog title
                JOptionPane.INFORMATION_MESSAGE // Dialog type
        );
    }
 
// Option 2: Search book by title 
public void searchBookByTitle() {

    while (true) {
        String title = JOptionPane.showInputDialog(
                null,
                "Enter the book title to search :",
                "Search Book by Title",
                JOptionPane.QUESTION_MESSAGE
        );
 
        // If the user cancels or enters nothing, exit this option
        if (title == null || title.trim().isEmpty()) {
            break;
        }
 
        StringBuilder result = new StringBuilder();
        String searchTitle = title.trim().toLowerCase();

        int matchCount = 0;
 
        for (int i = 0; i < bookCount; i++) {
            if (books[i].getTitle().trim().toLowerCase().equals(searchTitle)) {

                Book b = books[i];

                result.append("Book ").append(matchCount + 1).append(":\n")
                        .append("Title: ").append(b.getTitle()).append("\n")
                        .append("Author: ").append(b.getAuthor()).append("\n")
                        .append("Available: ").append(b.isAvailable() ? "Yes" : "No")
                        .append("\n\n");

                matchCount++;
            }

        }
 
        if (matchCount > 0) {
            JOptionPane.showMessageDialog(null, result.toString(), matchCount + " Match(es) Found", JOptionPane.INFORMATION_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(null, "Cannot find the book \"" + title + "\"", "Book Not Found", JOptionPane.WARNING_MESSAGE);
        }
    }
}
 
//option 3: add new booksz

    public void addNewBook() {

        String title, author, isbn, category, strPrice;

        double price;
 
        // Title input loop
        while (true) {

            title = JOptionPane.showInputDialog(null, "Enter book title:", "Add Book", JOptionPane.QUESTION_MESSAGE);

            if (title == null || title.trim().isEmpty()) {
                JOptionPane.showMessageDialog(null, "Book title is required.", "Invalid Input", JOptionPane.ERROR_MESSAGE);
            } else {
                break;
            }
        }
 
        // Author input loop
        while (true) {
            author = JOptionPane.showInputDialog(null, "Enter book author:", "Add Book", JOptionPane.QUESTION_MESSAGE);

            if (author == null || author.trim().isEmpty()) {
                JOptionPane.showMessageDialog(null, "Book author is required.", "Invalid Input", JOptionPane.ERROR_MESSAGE);
            } else if (author.trim().matches("\\d+")) {
                JOptionPane.showMessageDialog(null, "Author name cannot be only numbers.", "Invalid Input", JOptionPane.ERROR_MESSAGE);
            } else {
                break;
            }
        }
 
        // ISBN input loop
        while (true) {
            isbn = JOptionPane.showInputDialog(null, "Enter book ISBN:", "Add Book", JOptionPane.QUESTION_MESSAGE);

            if (isbn == null || isbn.trim().isEmpty()) {
                JOptionPane.showMessageDialog(null, "Book ISBN is required.", "Invalid Input", JOptionPane.ERROR_MESSAGE);
            } else {
                isbn = isbn.trim().replace("-", "");
                if (!isbn.matches("\\d{10}|\\d{13}")) {
                    JOptionPane.showMessageDialog(null, "Invalid ISBN. It must be 10 or 13 digits (numbers only).", "Invalid Input", JOptionPane.ERROR_MESSAGE);
                } else {
                    break;
                }
            }
        }
 
        // Price input loop
        while (true) {

            strPrice = JOptionPane.showInputDialog(null, "Enter book price:", "Add Book", JOptionPane.QUESTION_MESSAGE);

            if (strPrice == null || strPrice.trim().isEmpty()) {
                JOptionPane.showMessageDialog(null, "Book price is required.", "Invalid Input", JOptionPane.ERROR_MESSAGE);
            } else {
                
                try {

                    price = Double.parseDouble(strPrice.trim());

                    if (price < 0) {
                        JOptionPane.showMessageDialog(null, "Price must be a positive number.", "Invalid Input", JOptionPane.ERROR_MESSAGE);
                    } else {
                        break;
                    }

                } catch (NumberFormatException e) {
                    JOptionPane.showMessageDialog(null, "Invalid price. Please enter a positive number.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        }
 
        // Category input loop
        while (true) {

            category = JOptionPane.showInputDialog(null, "Enter book category:", "Add Book", JOptionPane.QUESTION_MESSAGE);

            if (category == null || category.trim().isEmpty()) {
                JOptionPane.showMessageDialog(null, "Book category is required.", "Invalid Input", JOptionPane.ERROR_MESSAGE);
            } else if (!category.trim().matches("[a-zA-Z ]+")) {
                JOptionPane.showMessageDialog(null, "Category must contain only letters and spaces.", "Invalid Input", JOptionPane.ERROR_MESSAGE);
            } else {
                break;
            }
        }
 
        // Add book (available = true by default)
        books[bookCount] = new Book(title.trim(), author.trim(), isbn.trim(), Double.parseDouble(strPrice.trim()), category.trim(), true);

        bookCount++;
 
        JOptionPane.showMessageDialog(null, "Book successfully added!", "Success", JOptionPane.INFORMATION_MESSAGE);
    }
 
    //option 4:total cost

    public void displayTotalBookCost() {
 
        double totalCost = 0.0; // Variable to store the total price of all books
 
        // Create a JTextArea to display the output in a scrollable, multiline text box
        JTextArea textArea = new JTextArea();
 
        // Use a monospaced font to ensure table columns line up properly
        textArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
 
        // Make the JTextArea read-only
        textArea.setEditable(false);
 
        // Use StringBuilder to construct the formatted display text
        StringBuilder sb = new StringBuilder();
 
        // Add title/header for the section
        sb.append("Books and Their Prices:\n\n");
 
        // Create column headers with proper alignment using format specifiers
        sb.append(String.format("%-5s %-30s %-20s %-10s\n", "No.", "Title", "Author", "Price"));
 
        // Add a visual separator line under the header
        sb.append("-------------------------------------------------------------\n");
 
        // Loop through the books array to list each book's details
        for (int i = 0; i < bookCount; i++) {
 
            Book b = books[i];                 // Get the current book object           
            totalCost += b.getPrice();         // Add the book's price to the running total
 
            // Add a row to the output for this book (with index, title, author, and price)
            sb.append(String.format(
                    "%-5d %-30s %-20s $%-8.2f\n",
                    i + 1, // Book number (1-based)
                    b.getTitle(), // Book title
                    b.getAuthor(), // Book author
                    b.getPrice() // Book price (2 decimal places)
            ));
        }
 
        // Append the total cost after the book list
        sb.append(String.format("\nTotal cost of all books: $%.2f", totalCost));
 
        // Set the constructed text to the JTextArea
        textArea.setText(sb.toString());
 
        // Display the JTextArea in a scrollable dialog box
        JOptionPane.showMessageDialog(
                null,
                new JScrollPane(textArea), // Add scroll in case of many books
                "Total Book Cost", // Dialog title
                JOptionPane.INFORMATION_MESSAGE // Dialog type
        );
    }
}

 

 