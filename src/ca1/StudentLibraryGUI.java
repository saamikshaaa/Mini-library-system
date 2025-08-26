/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package ca1;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import javax.swing.BorderFactory;
import javax.swing.JOptionPane;

/**
 *
 * @author Samiksha vishnuprasad, DIT/FT/2A/02, P2436625
 */
public class StudentLibraryGUI extends javax.swing.JFrame {

    // stores students
    static private ArrayList<Student> studentList = new ArrayList<>();
    
    //stores books
    private ArrayList<Book> bookList = new ArrayList<>();
    
    /** 
     * Creates new form studentLibraryGUI
     */
    public StudentLibraryGUI() {
        initComponents();
        
        loadData();

        
        // search - radio button input
        studentRadioBtn.setActionCommand("student");
        bookRadioBtn.setActionCommand("book");
    }
    
    
    private void loadData() {  
        File students = new File("students.txt");
        //loadStudentData(students);
        loadStudentDataS("students.txt");
        
        File books = new File("books.txt");
        loadBookDataS(books);
    }
    


    private void loadStudentData(File fileName){
        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            
            studentList.clear();
                    
            String line;
            
            // read the total number of students
            line = reader.readLine();
            int totalNumStudents = Integer.parseInt(line.replace(";", "").trim());
            // show first student by default in GUI
            studentPanel.setBorder(BorderFactory.createTitledBorder("Student 1 of " + totalNumStudents));
            
            // read each student info
            for (int i=1 ; i<=totalNumStudents; i++){
                String studentInfoLine = reader.readLine();
                String[] studentInfoArray = studentInfoLine.split(";");
                
                //read student name and ID
                String studentName = studentInfoArray[0].trim();
                String studentID = studentInfoArray[1].trim();
                
                // read number of books borrowed by student
                String booksBorrowedNumLine = reader.readLine();
                int booksBorrowedNum = Integer.parseInt(booksBorrowedNumLine.replace(";", "").trim());
                
                // show first book by default in GUI
                if (booksBorrowedNum > 0){
                    bookPanel.setBorder(BorderFactory.createTitledBorder("Book 1 of " + booksBorrowedNum));
                } else {
                    bookPanel.setBorder(BorderFactory.createTitledBorder("Book 0 of " + booksBorrowedNum));
                }
                
                // create an arrayList of books to store books borrowed by student
                ArrayList<Book> books = new ArrayList<>();

                // read books borrowed info for student
                for (int j = 0; j < booksBorrowedNum; j++) {
                    // Read each book info borrowed by student
                    String booksBorrowedInfoLine = reader.readLine();
                    String[] booksBorrowedInfoArray = booksBorrowedInfoLine.split(";");

                    // read book borrowed info
                    String title = booksBorrowedInfoArray[0].trim();
                    String author = booksBorrowedInfoArray[1].trim();
                    String isbn = booksBorrowedInfoArray[2].trim();
                    double price = Double.parseDouble(booksBorrowedInfoArray[3].trim());
                    String category = booksBorrowedInfoArray[4].trim();
                    boolean isAvailable = false; // false by default since book is borrowed

                    // Create Book object and add to list
                    Book bookBorrowedInfo = new Book(title, author, isbn, price, category, isAvailable);
                    books.add(bookBorrowedInfo);
                }

                // Store student-info-obj into studentList array
                Student student = new Student(studentName, studentID, books);
                studentList.add(student);
                
            }
            
            // Display student info from studentList in output for checking
            for (Student student : studentList) {
                System.out.println("Name: " + student.getName());
                System.out.println("Admin No: " + student.getAdminNo());

                ArrayList<Book> books = student.getBorrowedBooks();
                if (books.isEmpty()) {
                    System.out.println("  No books borrowed.");
                } else {
                    System.out.println("Books borrowed:");
                    for (Book book : books) {
                        System.out.println("  - " + book.getTitle() + " by " + book.getAuthor() +
                                           " ($" + book.getPrice() + ")");
                    }
                }
                System.out.println(); // blank line between students
            }

            System.out.println("Loaded " + studentList.size() + " students successfully.");

            // set the GUI to display first student and their first book (if any)
            Student firstStudent = studentList.get(0);
            studentName.setText(firstStudent.getName());
            studentId.setText(firstStudent.getAdminNo());

            ArrayList<Book> borrowed = firstStudent.getBorrowedBooks();
            if (!borrowed.isEmpty()) {
                Book firstBook = borrowed.get(0);
                bookTitle.setText(firstBook.getTitle());
                bookAuthor.setText(firstBook.getAuthor());
                bookISBN.setText(firstBook.getIsbn()); 
                bookAvailability.setText(firstBook.isAvailable() ? "true" : "false");

                bookPanel.setBorder(BorderFactory.createTitledBorder("Book 1 of " + borrowed.size()));
            } else {
                // No books borrowed
                bookPanel.setBorder(BorderFactory.createTitledBorder("Book 0 of 0"));
                bookTitle.setText("No book borrowed");
                bookAuthor.setText("-");
                bookISBN.setText("-");
                bookAvailability.setText("-");
            }

        } catch(FileNotFoundException e) {
            System.err.println("File not found: " + e.getMessage());
        } catch(NullPointerException e) {
            System.err.println("File is empty: " + e.getMessage());
        } catch(IOException e) {
            System.err.println("I/O error: " + e.getMessage());
        } catch(NumberFormatException e) {
            System.err.println("Number format error: " + e.getMessage());
        }
    }




    private void loadBookData(File fileName) {
        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            
            bookList.clear();
            
            String line;

            // read the total number of books
            line = reader.readLine();
            int totalNumBooks = Integer.parseInt(line.replace(";", "").trim());
            System.out.println("\n\n\nLoading " + totalNumBooks + " books...");

            // eead each book's info
            for (int i = 0; i < totalNumBooks; i++) {
                String bookInfoLine = reader.readLine();
                
                System.out.println("Reading line: " + bookInfoLine);              
                
                if (bookInfoLine == null || bookInfoLine.isEmpty()) continue;

                bookInfoLine = bookInfoLine.replaceAll("\\s+$", "").replaceAll(";$", ""); // remove last semicolon
                String[] bookInfoArray = bookInfoLine.split(";");
                if (bookInfoArray.length != 6) {
                    System.err.println("Invalid book info on line " + (i + 2));
                    continue;
                }

                String title = bookInfoArray[0].trim();
                String author = bookInfoArray[1].trim();
                String isbn = bookInfoArray[2].trim();
                double price = Double.parseDouble(bookInfoArray[3].trim());
                String category = bookInfoArray[4].trim();
                boolean isAvailable = Boolean.parseBoolean(bookInfoArray[5].trim());

                // Create and add the Book object
                Book book = new Book(title, author, isbn, price, category, isAvailable);
                bookList.add(book);
            }

            // To display all book info from bookList for checking
            for (Book book : bookList) {
                System.out.println("\nTitle: " + book.getTitle());
                System.out.println("Author: " + book.getAuthor());
                System.out.println("ISBN: " + book.getIsbn());
                System.out.println("Category: " + book.getCategory());
                System.out.println("Price: $" + book.getPrice());
                System.out.println("Availability: " + (book.isAvailable() ? "Available" : "Not Available"));
                System.out.println(); // blank line between books
            }

        System.out.println("Loaded " + bookList.size() + " books successfully.");
        } catch (FileNotFoundException e) {
            System.err.println("File not found: " + e.getMessage());
        } catch (IOException e) {
            System.err.println("I/O error: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.err.println("Number format error: " + e.getMessage());
        }
    }

    
    
    
    //reading from student file (serialisation)
    @SuppressWarnings("unchecked")
    public void loadStudentDataS(String filename) {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(filename))) {
            // Read and cast
            studentList = (ArrayList<Student>) ois.readObject();

            // Use it like normal
            System.out.println("\nNumber of students: " + studentList.size());
            System.out.println();

        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Failed to load students data.");
            e.printStackTrace();
            return;
        }
    
        // Display student info from studentList in output for checking
            for (Student student : studentList) {
                System.out.println("Name: " + student.getName());
                System.out.println("Admin No: " + student.getAdminNo());

                ArrayList<Book> books = student.getBorrowedBooks();
                if (books.isEmpty()) {
                    System.out.println("  No books borrowed.");
                } else {
                    System.out.println("Books borrowed:");
                    for (Book book : books) {
                        System.out.println("  - " + book.getTitle() + " by " + book.getAuthor() +
                                           " ($" + book.getPrice() + ")");
                    }
                }
                System.out.println(); // blank line between students
            }

            System.out.println("Loaded " + studentList.size() + " students successfully.");

            // set the GUI to display first student and their first book (if any)
            Student firstStudent = studentList.get(0);
            studentName.setText(firstStudent.getName());
            studentId.setText(firstStudent.getAdminNo());

            ArrayList<Book> borrowed = firstStudent.getBorrowedBooks();
            if (!borrowed.isEmpty()) {
                Book firstBook = borrowed.get(0);
                bookTitle.setText(firstBook.getTitle());
                bookAuthor.setText(firstBook.getAuthor());
                bookISBN.setText(firstBook.getIsbn()); 
                bookAvailability.setText(firstBook.isAvailable() ? "true" : "false");

                bookPanel.setBorder(BorderFactory.createTitledBorder("Book 1 of " + borrowed.size()));
            } else {
                // No books borrowed
                bookPanel.setBorder(BorderFactory.createTitledBorder("Book 0 of 0"));
                bookTitle.setText("No book borrowed");
                bookAuthor.setText("-");
                bookISBN.setText("-");
                bookAvailability.setText("-");
            }
    }    
    
    
    //reading from book file (serialisation)
    private void loadBookDataS(File fileName) {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(fileName))) {
            // Read the ArrayList<Book> directly
            bookList = (ArrayList<Book>) ois.readObject();

            System.out.println("\nNumber of books: " + bookList.size());
            System.out.println();

        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }

        // Display book info from bookList for checking
        for (Book book : bookList) {
            System.out.println("Title: " + book.getTitle());
            System.out.println("Author: " + book.getAuthor());
            System.out.println("ISBN: " + book.getIsbn());
            System.out.println("Category: " + book.getCategory());
            System.out.println("Price: $" + book.getPrice());
            System.out.println("Availability: " + (book.isAvailable() ? "Available" : "Not Available"));
            System.out.println();
        }

        System.out.println("Loaded " + bookList.size() + " books successfully.");
    }
              
    
    //save to student file (serialisation)
    public static void saveToStudentFile(ArrayList<Student> list, String filename) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filename))) {
            oos.writeObject(list);
            System.out.println("\nSaved to " + filename);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    
    // saving book data to file (serialisation)
    public static void saveToBookFile(ArrayList<Book> bookList, String filename) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filename))) {
            oos.writeObject(bookList);
            System.out.println("Books saved successfully to " + filename);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    
    // display student and their first book
    private void displayStudent(Student student, int studentIndex, int totalStudents) {
        // Update student panel title
        studentPanel.setBorder(BorderFactory.createTitledBorder(
            "Student " + (studentIndex + 1) + " of " + totalStudents
        ));

        // Set student details
        studentName.setText(student.getName());
        studentId.setText(student.getAdminNo());

        // Get borrowed books and update UI
        ArrayList<Book> borrowed = student.getBorrowedBooks();
        if (!borrowed.isEmpty()) {
            Book firstBook = borrowed.get(0);
            bookTitle.setText(firstBook.getTitle());
            bookAuthor.setText(firstBook.getAuthor());
            bookISBN.setText(firstBook.getIsbn()); 
            bookAvailability.setText(firstBook.isAvailable() ? "true" : "false");

            bookPanel.setBorder(BorderFactory.createTitledBorder(
                "Book 1 of " + borrowed.size()
            ));
        } else {
            // No books borrowed
            bookPanel.setBorder(BorderFactory.createTitledBorder("Book 0 of 0"));
            bookTitle.setText("No book borrowed");
            bookAuthor.setText("-");
            bookISBN.setText("-");
            bookAvailability.setText("-");
        }
    }
    
    
    // find current student index by ID
    private int getCurrentStudentIndex() {
        String currentStudentId = studentId.getText();
        for (int i = 0; i < studentList.size(); i++) {
            if (studentList.get(i).getAdminNo().equals(currentStudentId)) {
                return i;
            }
        }
        return -1; // student not found
    }

    
    // display a specific book of a student
    private void displayBook(Book book, int bookIndex, int totalBooks) {
        if (book != null) {
            bookTitle.setText(book.getTitle());
            bookAuthor.setText(book.getAuthor());
            bookISBN.setText(book.getIsbn());
            bookAvailability.setText(book.isAvailable() ? "true" : "false");
            bookPanel.setBorder(BorderFactory.createTitledBorder(
                "Book " + (bookIndex + 1) + " of " + totalBooks
            ));
        } else {
            bookTitle.setText("No book borrowed");
            bookAuthor.setText("-");
            bookISBN.setText("-");
            bookAvailability.setText("-");
            bookPanel.setBorder(BorderFactory.createTitledBorder("Book 0 of 0"));
        }
    }




    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        buttonGroup1 = new javax.swing.ButtonGroup();
        jLabel1 = new javax.swing.JLabel();
        studentPanel = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        studentName = new javax.swing.JTextField();
        studentId = new javax.swing.JTextField();
        studentPrevBtn = new javax.swing.JButton();
        studentNextBtn = new javax.swing.JButton();
        studentFirstBtn = new javax.swing.JButton();
        studentLastBtn = new javax.swing.JButton();
        bookPanel = new javax.swing.JPanel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        bookTitle = new javax.swing.JTextField();
        bookAuthor = new javax.swing.JTextField();
        bookISBN = new javax.swing.JTextField();
        bookAvailability = new javax.swing.JTextField();
        bookPrevBtn = new javax.swing.JButton();
        bookNextBtn = new javax.swing.JButton();
        bookFirstBtn = new javax.swing.JButton();
        bookLastBtn = new javax.swing.JButton();
        returnBookBtn = new javax.swing.JButton();
        jPanel4 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        resultTextArea = new javax.swing.JTextArea();
        studentInfoBtn = new javax.swing.JButton();
        borrowBookBtn = new javax.swing.JButton();
        exitBtn = new javax.swing.JButton();
        jPanel3 = new javax.swing.JPanel();
        studentRadioBtn = new javax.swing.JRadioButton();
        bookRadioBtn = new javax.swing.JRadioButton();
        searchInput = new javax.swing.JTextField();
        searchBtn = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowClosing(java.awt.event.WindowEvent evt) {
                formWindowClosing(evt);
            }
        });

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel1.setText("Student Library System");

        studentPanel.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.LOWERED), "Student 1 of 3", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.TOP, new java.awt.Font("Segoe UI", 1, 14))); // NOI18N

        jLabel2.setText("Name:");

        jLabel3.setText("Student ID:");

        studentName.setEditable(false);

        studentId.setEditable(false);

        studentPrevBtn.setText("Previous");
        studentPrevBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                studentPrevBtnActionPerformed(evt);
            }
        });

        studentNextBtn.setText("Next");
        studentNextBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                studentNextBtnActionPerformed(evt);
            }
        });

        studentFirstBtn.setText("First");
        studentFirstBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                studentFirstBtnActionPerformed(evt);
            }
        });

        studentLastBtn.setText("Last");
        studentLastBtn.setToolTipText("");
        studentLastBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                studentLastBtnActionPerformed(evt);
            }
        });

        bookPanel.setBackground(new java.awt.Color(204, 204, 204));
        bookPanel.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED), "Book 1 of 2", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.TOP, new java.awt.Font("Segoe UI", 1, 12))); // NOI18N

        jLabel4.setText("Title:");

        jLabel5.setText("Author:");

        jLabel6.setText("ISBN:");

        jLabel7.setText("Available:");

        bookTitle.setEditable(false);

        bookAuthor.setEditable(false);

        bookISBN.setEditable(false);

        bookAvailability.setEditable(false);

        bookPrevBtn.setText("Previous");
        bookPrevBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                bookPrevBtnActionPerformed(evt);
            }
        });

        bookNextBtn.setText("Next");
        bookNextBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                bookNextBtnActionPerformed(evt);
            }
        });

        bookFirstBtn.setText("First");
        bookFirstBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                bookFirstBtnActionPerformed(evt);
            }
        });

        bookLastBtn.setText("Last");
        bookLastBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                bookLastBtnActionPerformed(evt);
            }
        });

        returnBookBtn.setText("Return book");
        returnBookBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                returnBookBtnActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout bookPanelLayout = new javax.swing.GroupLayout(bookPanel);
        bookPanel.setLayout(bookPanelLayout);
        bookPanelLayout.setHorizontalGroup(
            bookPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, bookPanelLayout.createSequentialGroup()
                .addGroup(bookPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(bookPanelLayout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addGroup(bookPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jLabel4)
                            .addComponent(jLabel5)
                            .addComponent(jLabel6)
                            .addComponent(jLabel7))
                        .addGap(18, 18, 18)
                        .addGroup(bookPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(bookAuthor, javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(bookTitle)
                            .addComponent(bookISBN)
                            .addComponent(bookAvailability, javax.swing.GroupLayout.Alignment.TRAILING)))
                    .addGroup(bookPanelLayout.createSequentialGroup()
                        .addContainerGap(18, Short.MAX_VALUE)
                        .addGroup(bookPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(returnBookBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 348, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(bookPanelLayout.createSequentialGroup()
                                .addComponent(bookPrevBtn)
                                .addGap(18, 18, 18)
                                .addComponent(bookNextBtn)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(bookFirstBtn, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addGap(18, 18, 18)
                                .addComponent(bookLastBtn)))))
                .addGap(21, 21, 21))
        );
        bookPanelLayout.setVerticalGroup(
            bookPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(bookPanelLayout.createSequentialGroup()
                .addGap(23, 23, 23)
                .addGroup(bookPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(bookTitle, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel4))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(bookPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(bookAuthor, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel5))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(bookPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(bookISBN, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel6))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(bookPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel7)
                    .addComponent(bookAvailability, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(36, 36, 36)
                .addGroup(bookPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(bookPrevBtn)
                    .addComponent(bookNextBtn)
                    .addComponent(bookFirstBtn)
                    .addComponent(bookLastBtn))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(returnBookBtn)
                .addContainerGap(20, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout studentPanelLayout = new javax.swing.GroupLayout(studentPanel);
        studentPanel.setLayout(studentPanelLayout);
        studentPanelLayout.setHorizontalGroup(
            studentPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(studentPanelLayout.createSequentialGroup()
                .addGap(12, 12, 12)
                .addGroup(studentPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(studentPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addGroup(studentPanelLayout.createSequentialGroup()
                            .addGroup(studentPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                .addComponent(jLabel2)
                                .addComponent(jLabel3))
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                            .addGroup(studentPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(studentId)
                                .addComponent(studentName)))
                        .addGroup(studentPanelLayout.createSequentialGroup()
                            .addGap(6, 6, 6)
                            .addComponent(studentPrevBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 86, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGap(18, 18, 18)
                            .addComponent(studentNextBtn, javax.swing.GroupLayout.DEFAULT_SIZE, 81, Short.MAX_VALUE)
                            .addGap(18, 18, 18)
                            .addComponent(studentFirstBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 84, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGap(18, 18, 18)
                            .addComponent(studentLastBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 88, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(studentPanelLayout.createSequentialGroup()
                        .addGap(6, 6, 6)
                        .addComponent(bookPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(17, Short.MAX_VALUE))
        );
        studentPanelLayout.setVerticalGroup(
            studentPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(studentPanelLayout.createSequentialGroup()
                .addGap(28, 28, 28)
                .addGroup(studentPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(studentName, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel2))
                .addGap(18, 18, 18)
                .addGroup(studentPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(studentId, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel3))
                .addGap(26, 26, 26)
                .addGroup(studentPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(studentPrevBtn)
                    .addComponent(studentNextBtn)
                    .addComponent(studentFirstBtn)
                    .addComponent(studentLastBtn))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 32, Short.MAX_VALUE)
                .addComponent(bookPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(16, 16, 16))
        );

        jPanel4.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.LOWERED), "Search result:", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.TOP, new java.awt.Font("Segoe UI", 1, 14))); // NOI18N

        resultTextArea.setEditable(false);
        resultTextArea.setColumns(20);
        resultTextArea.setRows(5);
        jScrollPane1.setViewportView(resultTextArea);

        studentInfoBtn.setText("Display student information");
        studentInfoBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                studentInfoBtnActionPerformed(evt);
            }
        });

        borrowBookBtn.setText("Borrow book");
        borrowBookBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                borrowBookBtnActionPerformed(evt);
            }
        });

        exitBtn.setText("Exit");
        exitBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                exitBtnActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel4Layout.createSequentialGroup()
                .addGap(21, 21, 21)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(exitBtn, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jScrollPane1)
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel4Layout.createSequentialGroup()
                        .addComponent(borrowBookBtn, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGap(18, 18, 18)
                        .addComponent(studentInfoBtn)))
                .addGap(14, 14, 14))
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(jScrollPane1)
                .addGap(18, 18, 18)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(borrowBookBtn)
                    .addComponent(studentInfoBtn))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(exitBtn)
                .addGap(25, 25, 25))
        );

        jPanel3.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.LOWERED), "Search:", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.TOP, new java.awt.Font("Segoe UI", 1, 14))); // NOI18N

        buttonGroup1.add(studentRadioBtn);
        studentRadioBtn.setText("By student");

        buttonGroup1.add(bookRadioBtn);
        bookRadioBtn.setText("By book");

        searchInput.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.LOWERED));

        searchBtn.setText("Search");
        searchBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                searchBtnActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(23, 23, 23)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(searchInput, javax.swing.GroupLayout.PREFERRED_SIZE, 363, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addComponent(studentRadioBtn)
                        .addGap(18, 18, 18)
                        .addComponent(bookRadioBtn))
                    .addComponent(searchBtn))
                .addContainerGap(17, Short.MAX_VALUE))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(studentRadioBtn, javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(bookRadioBtn, javax.swing.GroupLayout.Alignment.TRAILING))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(searchInput, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(searchBtn)
                .addContainerGap(14, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(20, 20, 20)
                        .addComponent(studentPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(28, 28, 28)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jPanel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(365, 365, 365)
                        .addComponent(jLabel1)))
                .addContainerGap(28, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addComponent(jLabel1)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jPanel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addComponent(studentPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(16, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void searchBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_searchBtnActionPerformed
        String filterBy = buttonGroup1.getSelection().getActionCommand();
        String input = searchInput.getText().trim();

        boolean found = false;
        String result = "";

        if (filterBy.equals("student")){
            
            studentInfoBtn.setEnabled(true);
            borrowBookBtn.setEnabled(false);

            if (input == null || input.equals("") || input.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please input student name or ID.");
                return;
            } else {
                resultTextArea.setText(""); // Clear error
            }

            for (Student s : studentList){
                if (s.getName().equalsIgnoreCase(input) || s.getAdminNo().equalsIgnoreCase(input)){
                    found = true;
                    result += "Name: " + s.getName() + "\n";
                    result += "ID: " + s.getAdminNo() + "\n";
                }
            }

            if (found) {
                resultTextArea.setText(result);
            } else {
                resultTextArea.setText("No such student found");
            }
        } else if (filterBy.equals("book")) {
            
            studentInfoBtn.setEnabled(false);
            
            if (input == null || input.equals("") || input.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please input book title or ISBN.");
                return;
            } else {
                resultTextArea.setText(""); // Clear error
            }

            for (Book b : bookList){
                if (b.getTitle().equalsIgnoreCase(input) || b.getIsbn().equalsIgnoreCase(input)){
                    found = true;
                    result += "Title: " + b.getTitle() + "\n";
                    result += "Available: " + b.isAvailable() + "\n";
                    
                    if (b.isAvailable() == false){
                        borrowBookBtn.setEnabled(false);
                    } else {
                        borrowBookBtn.setEnabled(true);
                    }
                }
            }
            

            if (found) {
                resultTextArea.setText(result);
            } else {
                resultTextArea.setText("No such book found");
            }
        }
    }//GEN-LAST:event_searchBtnActionPerformed

    private void studentFirstBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_studentFirstBtnActionPerformed
        displayStudent(studentList.get(0), 0, studentList.size());
    }//GEN-LAST:event_studentFirstBtnActionPerformed

    private void studentLastBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_studentLastBtnActionPerformed
        int lastIndex = studentList.size() - 1;
        displayStudent(studentList.get(lastIndex), lastIndex, studentList.size());
    }//GEN-LAST:event_studentLastBtnActionPerformed

    private void studentPrevBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_studentPrevBtnActionPerformed
        String currentStudentId = studentId.getText();
        int currentIndex = -1;

        for (int i = 0; i < studentList.size(); i++) {
            if (studentList.get(i).getAdminNo().equals(currentStudentId)) {
                currentIndex = i;
                break;
            }
        }

        if (currentIndex == 0) {
            JOptionPane.showMessageDialog(this, "This is the first student.");
            return;
        }

        displayStudent(studentList.get(currentIndex - 1), currentIndex - 1, studentList.size());
    }//GEN-LAST:event_studentPrevBtnActionPerformed

    private void studentNextBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_studentNextBtnActionPerformed
        String currentStudentId = studentId.getText();
        int currentIndex = -1;

        for (int i = 0; i < studentList.size(); i++) {
            if (studentList.get(i).getAdminNo().equals(currentStudentId)) {
                currentIndex = i;
                break;
            }
        }

        if (currentIndex == studentList.size() - 1) {
            JOptionPane.showMessageDialog(this, "This is the last student.");
            return;
        }

        displayStudent(studentList.get(currentIndex + 1), currentIndex + 1, studentList.size());
    }//GEN-LAST:event_studentNextBtnActionPerformed

    private void bookPrevBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bookPrevBtnActionPerformed
        int studentIndex = getCurrentStudentIndex();
        if (studentIndex == -1) {
            JOptionPane.showMessageDialog(this, "Student not found.");
            return;
        }

        ArrayList<Book> borrowed = studentList.get(studentIndex).getBorrowedBooks();
        if (borrowed.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No books borrowed.");
            return;
        }

        String currentBookISBN = bookISBN.getText();
        int currentBookIndex = -1;
        for (int i = 0; i < borrowed.size(); i++) {
            if (borrowed.get(i).getIsbn().equals(currentBookISBN)) {
                currentBookIndex = i;
                break;
            }
        }

        if (currentBookIndex <= 0) {
            JOptionPane.showMessageDialog(this, "This is the first book.");
        } else {
            displayBook(borrowed.get(currentBookIndex - 1), currentBookIndex - 1, borrowed.size());
        }
    }//GEN-LAST:event_bookPrevBtnActionPerformed

    private void bookNextBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bookNextBtnActionPerformed
        int studentIndex = getCurrentStudentIndex();
        if (studentIndex == -1) {
            JOptionPane.showMessageDialog(this, "Student not found.");
            return;
        }

        ArrayList<Book> borrowed = studentList.get(studentIndex).getBorrowedBooks();
        if (borrowed.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No books borrowed.");
            return;
        }

        String currentBookISBN = bookISBN.getText();
        int currentBookIndex = -1;
        for (int i = 0; i < borrowed.size(); i++) {
            if (borrowed.get(i).getIsbn().equals(currentBookISBN)) {
                currentBookIndex = i;
                break;
            }
        }

        if (currentBookIndex == borrowed.size() - 1) {
            JOptionPane.showMessageDialog(this, "This is the last book.");
        } else {
            displayBook(borrowed.get(currentBookIndex + 1), currentBookIndex + 1, borrowed.size());
        }
    }//GEN-LAST:event_bookNextBtnActionPerformed

    private void bookFirstBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bookFirstBtnActionPerformed
        int studentIndex = getCurrentStudentIndex();
        if (studentIndex == -1) {
            JOptionPane.showMessageDialog(this, "Student not found.");
            return;
        }

        ArrayList<Book> borrowed = studentList.get(studentIndex).getBorrowedBooks();
        if (borrowed.isEmpty()) {
            displayBook(null, 0, 0);
        } else {
            displayBook(borrowed.get(0), 0, borrowed.size());
        }
    }//GEN-LAST:event_bookFirstBtnActionPerformed

    private void bookLastBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bookLastBtnActionPerformed
        int studentIndex = getCurrentStudentIndex();
        if (studentIndex == -1) {
            JOptionPane.showMessageDialog(this, "Student not found.");
            return;
        }

        ArrayList<Book> borrowed = studentList.get(studentIndex).getBorrowedBooks();
        if (borrowed.isEmpty()) {
            displayBook(null, 0, 0);
        } else {
            int lastIndex = borrowed.size() - 1;
            displayBook(borrowed.get(lastIndex), lastIndex, borrowed.size());
        }

    }//GEN-LAST:event_bookLastBtnActionPerformed

    private void returnBookBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_returnBookBtnActionPerformed
        String ISBN = bookISBN.getText().trim();
        
        // find the Book object
        Book selectedBook = null;
        for (Book b : bookList) {
            if (b.getIsbn().equalsIgnoreCase(ISBN)) {
                selectedBook = b;
                break;
            }
        }
        
        if (selectedBook == null) {
            JOptionPane.showMessageDialog(null, "Book not found in book list.");
            return;
        }

        String currentStudentId = studentId.getText().trim();
        boolean studentFound = false;
        boolean bookReturned = false;

        for (Student s : studentList) {
            if (s.getAdminNo().equalsIgnoreCase(currentStudentId)) {
                studentFound = true;

                ArrayList<Book> borrowedBooks = s.getBorrowedBooks();
                Book bookToRemove = null;

                // match by ISBN
                for (Book b : borrowedBooks) {
                    if (b.getIsbn().equalsIgnoreCase(selectedBook.getIsbn())) {
                        bookToRemove = b;
                        break;
                    }
                }

                if (bookToRemove != null) {
                    borrowedBooks.remove(bookToRemove); 
                    selectedBook.setAvailable(true);
                    JOptionPane.showMessageDialog(null, "Book returned successfully by " + s.getName());
                    bookReturned = true; 
                } else {
                    JOptionPane.showMessageDialog(null, "Book was not borrowed by " + s.getName());
                }

                break;
            }
        }

        if (!studentFound) {
            JOptionPane.showMessageDialog(null, "Student not found.");
        }

        // save changes to respective files only if the book was returned
        if (bookReturned) {
            saveToStudentFile(studentList, "students.txt");
            saveToBookFile(bookList, "books.txt");

            // load student and book files to display new changes
            loadStudentDataS("students.txt");
            loadBookDataS(new File("books.txt"));
        }
    }//GEN-LAST:event_returnBookBtnActionPerformed

    private void borrowBookBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_borrowBookBtnActionPerformed
        
        String resultText = resultTextArea.getText().trim();

        // extract ISBN from resultText
        String title = null;
        for (String line : resultText.split("\n")) {
            if (line.startsWith("Title:")) {
                // take everything after the first 6 characters
                title = line.substring(6).trim();
                break;
            }
        }

        // find the Book object from bookList
        Book selectedBook = null;
        for (Book b : bookList) {
            if (b.getTitle().equalsIgnoreCase(title)) {
                selectedBook = b;
                break;
            }
        }

        if (selectedBook == null) {
            JOptionPane.showMessageDialog(null, "Book not found in book list.");
            return;
        }
        
        String currentStudentId = studentId.getText().trim();
        
        // find the student and add book to their borrowedBooks
        boolean studentFound = false;
        for (Student s : studentList) {
            if (s.getAdminNo().equalsIgnoreCase(currentStudentId)) {
                studentFound = true;

                s.addBorrowedBook(selectedBook); 

                // mark book as not available
                selectedBook.setAvailable(false);

                JOptionPane.showMessageDialog(null, "Book borrowed successfully by " + s.getName());
                break;
            }
        }

        if (!studentFound) {
            JOptionPane.showMessageDialog(null, "Student not found.");
        }
        
        // save changes
        saveToStudentFile(studentList, "students.txt");
        saveToBookFile(bookList, "books.txt");
        
        // load student and book files to display new changes
        loadStudentDataS("students.txt");
        File books = new File("books.txt");
        loadBookDataS(books);
    }//GEN-LAST:event_borrowBookBtnActionPerformed

    private void studentInfoBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_studentInfoBtnActionPerformed
//        String studentResult = resultTextArea.getText().trim();
//
//        String[] lines = studentResult.split("\n");
//
//        String studentAdminNo = lines[1].split(":")[1].trim();
//        
//        int currentIndex = -1;
//        
//        // search for result student index in arraylist using student ID
//        for (int i=0; i<studentList.size(); i++){
//            if (studentList.get(i).getAdminNo().equals(studentAdminNo)){
//                currentIndex = i;
//                break;
//            }
//        }
//        
//        if(currentIndex == -1){
//            JOptionPane.showMessageDialog(this, "Student not found.");
//            return;
//        }
//        
//        Student resultStudent = studentList.get(currentIndex);
//        studentName.setText(resultStudent.getName());
//        studentId.setText(resultStudent.getAdminNo());
//        
//        ArrayList<Book> borrowed = resultStudent.getBorrowedBooks();
//        if (!borrowed.isEmpty()) {
//            Book firstBook = borrowed.get(0);
//            bookTitle.setText(firstBook.getTitle());
//            bookAuthor.setText(firstBook.getAuthor());
//            bookISBN.setText(firstBook.getIsbn()); 
//            bookAvailability.setText(firstBook.isAvailable() ? "true" : "false");
//
//            bookPanel.setBorder(BorderFactory.createTitledBorder("Book 1 of " + borrowed.size()));
//        } else {
//                // No books borrowed
//                bookPanel.setBorder(BorderFactory.createTitledBorder("Book 0 of 0"));
//                bookTitle.setText("No book borrowed");
//                bookAuthor.setText("-");
//                bookISBN.setText("-");
//                bookAvailability.setText("-");
//        }
        String studentResult = resultTextArea.getText().trim();
        String[] lines = studentResult.split("\n");

        // extract admin num from line 2
        String studentAdminNo = lines[1].split(":")[1].trim();

        // find student index
        int currentIndex = -1;
        for (int i = 0; i < studentList.size(); i++) {
            if (studentList.get(i).getAdminNo().equals(studentAdminNo)) {
                currentIndex = i;
                break;
            }
        }

        if (currentIndex == -1) {
            JOptionPane.showMessageDialog(this, "Student not found.");
            return;
        }

        // display the student + first book
        displayStudent(studentList.get(currentIndex), currentIndex, studentList.size());

    }//GEN-LAST:event_studentInfoBtnActionPerformed

    private void exitBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_exitBtnActionPerformed
        saveToStudentFile(studentList, "students.txt");
        saveToBookFile(bookList, "books.txt");
        
        int response = JOptionPane.showConfirmDialog(
            null,
            "Do you really want to exit this library?",
            "Exit Confirmation",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.QUESTION_MESSAGE
        );

        if (response == JOptionPane.YES_OPTION) {
            JOptionPane.showMessageDialog(this, "Library program terminated, thank you.");
            System.out.println("\n\nExiting the library...");
            dispose();
        } else {
            System.out.println("Exit cancelled.");
        }
        
    }//GEN-LAST:event_exitBtnActionPerformed

    private void formWindowClosing(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowClosing
        // TODO add your handling code here:
    }//GEN-LAST:event_formWindowClosing

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Windows".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(StudentLibraryGUI.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(StudentLibraryGUI.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(StudentLibraryGUI.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(StudentLibraryGUI.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new StudentLibraryGUI().setVisible(true);
            }
        });
    }
    
    

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextField bookAuthor;
    private javax.swing.JTextField bookAvailability;
    private javax.swing.JButton bookFirstBtn;
    private javax.swing.JTextField bookISBN;
    private javax.swing.JButton bookLastBtn;
    private javax.swing.JButton bookNextBtn;
    private javax.swing.JPanel bookPanel;
    private javax.swing.JButton bookPrevBtn;
    private javax.swing.JRadioButton bookRadioBtn;
    private javax.swing.JTextField bookTitle;
    private javax.swing.JButton borrowBookBtn;
    private javax.swing.ButtonGroup buttonGroup1;
    private javax.swing.JButton exitBtn;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextArea resultTextArea;
    private javax.swing.JButton returnBookBtn;
    private javax.swing.JButton searchBtn;
    private javax.swing.JTextField searchInput;
    private javax.swing.JButton studentFirstBtn;
    private javax.swing.JTextField studentId;
    private javax.swing.JButton studentInfoBtn;
    private javax.swing.JButton studentLastBtn;
    private javax.swing.JTextField studentName;
    private javax.swing.JButton studentNextBtn;
    private javax.swing.JPanel studentPanel;
    private javax.swing.JButton studentPrevBtn;
    private javax.swing.JRadioButton studentRadioBtn;
    // End of variables declaration//GEN-END:variables
}
