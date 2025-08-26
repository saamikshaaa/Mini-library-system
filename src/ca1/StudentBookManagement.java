/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ca1;

import java.io.*;
import java.util.ArrayList;

/**
 *
 * @author Samiksha vishnuprasad, DIT/FT/2A/02, P2436625
 */
public class StudentBookManagement {

    // ArrayList to store all students
    private ArrayList<Student> studentsArrayList;

    // ArrayList to store all books
    private ArrayList<Book> booksArrayList;

    // Constructor initializes empty ArrayLists
    public StudentBookManagement() {
        studentsArrayList = new ArrayList<>();
        booksArrayList = new ArrayList<>();
    }

    // Getter method to retrieve the list of students
    public ArrayList<Student> getStudents() {
        return studentsArrayList;
    }

    //---------------------------------- Student Methods -----------------------------------

    // Method to add a new student
    public String addStudent(Student student) {
        String name = student.getName().trim(); // Remove leading/trailing spaces
        String id = student.getAdminNo().trim().toLowerCase(); // Normalize ID to lowercase

        // Validation: Name cannot be empty
        if (name.isEmpty()) {
            return "Name cannot be empty.";
        }
        // Validation: Name must only contain letters and spaces
        if (!name.matches("[a-zA-Z ]+")) {
            return "Name must only contain letters and spaces.";
        }

        // Validation: ID cannot be empty
        if (id.isEmpty()) {
            return "ID cannot be empty.";
        }
        // Validation: ID must start with 'p' followed by 7 digits
        if (!id.matches("p\\d{7}")) {
            return "ID must start with 'p' followed by 7 digits.";
        }

        // Check for duplicate student ID
        for (Student s : studentsArrayList) {
            if (s.getAdminNo().equalsIgnoreCase(id)) {
                return "A student with this ID already exists.";
            }
        }

        // All validations passed — add student
        studentsArrayList.add(student);
        return "success";
    }

    // Method to delete a student by ID
    public String deleteStudent(String id) {
        // Validation: ID cannot be empty
        if (id == null || id.trim().isEmpty()) {
            return "Student ID cannot be empty.";
        }
        id = id.trim().toLowerCase(); // Normalize ID

        // Search and remove student by ID
        for (int i = 0; i < studentsArrayList.size(); i++) {
            if (studentsArrayList.get(i).getAdminNo().equalsIgnoreCase(id)) {
                studentsArrayList.remove(i);
                return "success";
            }
        }
        return "Student ID not found."; // ID not in list
    }

    // Method to search students by name
    public String searchStudentByName(String name) {
        // Validation: Name cannot be empty
        if (name == null || name.trim().isEmpty()) {
            return "Student name cannot be empty.";
        }

        int found = 0;
        StringBuilder result = new StringBuilder();

        // Loop through students to find matches
        for (Student s : studentsArrayList) {
            if (s.getName().equalsIgnoreCase(name) || s.getName().toLowerCase().contains(name.toLowerCase())) {
                result.append("Admin No: ").append(s.getAdminNo())
                        .append(", Name: ").append(s.getName()).append("\n");
                found++;
            }
        }

        if (found == 0) {
            return "No matching students found.";
        }

        return result.toString(); // Return all matches
    }

    // Method to get a student object by exact name
    public Student getStudentByName(String name) {
        if (name == null || name.trim().isEmpty()) {
            return null;
        }

        for (Student s : studentsArrayList) {
            if (s.getName().equalsIgnoreCase(name)) {
                return s; // Return the first exact match
            }
        }

        return null; // Not found
    }

    //---------------------------------- Book Methods -----------------------------------

    // Method to add a new book
    public String addNewBook(String title, String author, String isbn, String category, double price) {
        // Validation: Title cannot be empty
        if (title == null || title.trim().isEmpty()) {
            return "Book title is required.";
        }

        // Validation: Author cannot be empty or numeric only
        if (author == null || author.trim().isEmpty()) {
            return "Book author is required.";
        } else if (author.trim().matches("\\d+")) {
            return "Author name cannot be only numbers.";
        }

        // Validation: ISBN required and must be 10 or 13 digits
        if (isbn == null || isbn.trim().isEmpty()) {
            return "Book ISBN is required.";
        } else {
            isbn = isbn.trim().replace("-", ""); // Remove hyphens
            if (!isbn.matches("\\d{10}|\\d{13}")) {
                return "ISBN must be 10 or 13 digits.";
            }
        }

        // Check for duplicate ISBN
        for (Book b : booksArrayList) {
            if (b.getIsbn().equalsIgnoreCase(isbn)) {
                return "A book with this ISBN already exists.";
            }
        }

        // Validation: Price must be positive
        if (price < 0) {
            return "Price must be a positive number.";
        }

        // Validation: Category must be letters/spaces
        if (category == null || category.trim().isEmpty()) {
            return "Book category is required.";
        } else if (!category.trim().matches("[a-zA-Z ]+")) {
            return "Category must contain only letters and spaces.";
        }

        // Create new Book object (available = true)
        Book newBook = new Book(title.trim(), author.trim(), isbn.trim(), price, category.trim(), true);
        booksArrayList.add(newBook);

        return "success";
    }

    // Method to delete a book by ISBN
    public String deleteBook(String isbn) {
        if (isbn == null || isbn.trim().isEmpty()) {
            return "ISBN cannot be empty.";
        }
        isbn = isbn.trim().toLowerCase(); // Normalize ISBN

        for (int i = 0; i < booksArrayList.size(); i++) {
            if (booksArrayList.get(i).getIsbn().equalsIgnoreCase(isbn)) {
                booksArrayList.remove(i);
                return "success";
            }
        }
        return "Book with the given ISBN not found.";
    }

    // Method to search books by title (partial match)
    public String searchBookByTitle(String title) {
        if (title == null || title.trim().isEmpty()) {
            return "Book title cannot be empty.";
        }

        int found = 0;
        StringBuilder result = new StringBuilder();

        // Loop through books and collect matching results
        for (Book b : booksArrayList) {
            if (b.getTitle().toLowerCase().contains(title.toLowerCase())) {
                result.append("Title: ").append(b.getTitle()).append("\n")
                        .append("Author: ").append(b.getAuthor()).append("\n")
                        .append("Category: ").append(b.getCategory()).append("\n")
                        .append("Available: ").append(b.isAvailable() ? "Yes" : "No").append("\n\n");
                found++;
            }
        }

        if (found == 0) {
            return "No matching books found.";
        }

        return result.toString();
    }

    // Method to get a book object by exact title
    public Book getBookByTitle(String title) {
        if (title == null || title.trim().isEmpty()) {
            return null;
        }

        title = title.trim().toLowerCase(); // Normalize title

        for (Book b : booksArrayList) {
            if (b.getTitle().toLowerCase().equals(title)) {
                return b;
            }
        }

        return null; // Not found
    }

    //--------------------------- Save to TXT file before closing -----------------------------
    // Save all students to a text file
    public void saveStudentsToFile(String filename) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(filename))) {
            writer.println(studentsArrayList.size() + ";"); // First line = number of students
            for (Student s : studentsArrayList) {
                writer.println(s.getName() + ";" + s.getAdminNo()); // Each student on new line
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Save all books to a text file
    public void saveBooksToFile(String filename) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(filename))) {
            writer.println(booksArrayList.size() + ";"); // First line = number of books
            for (Book b : booksArrayList) {
                writer.println(b.getTitle() + ";" + b.getAuthor() + ";" + b.getIsbn() + ";" + b.getPrice() + ";" + b.getCategory() + ";" + b.isAvailable());
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }


}
