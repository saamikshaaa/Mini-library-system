/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package ca1;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import javax.swing.BorderFactory;
import javax.swing.JOptionPane;

/**
 *
 * @author Samiksha vishnuprasad, DIT/FT/2A/02, P2436625
 */
public class StudentBookFrame extends javax.swing.JFrame {

    // Store students and books in ArrayLists
    private ArrayList<Student> students = new ArrayList<>();
    private ArrayList<Book> books = new ArrayList<>();

    // Management class for handling operations (add, delete, search, save)
    private StudentBookManagement management;

    // Track currently displayed student and book
    private int currentStudentIndex = 0;
    private int currentBookIndex = 0;

    // Constructor - initializes GUI, loads data, and displays first student/book
    public StudentBookFrame() {
        initComponents();
        loadStudents();
        loadBooks();

        management = new StudentBookManagement();

        // Add loaded students and books to management to avoid duplicate creation
        for (Student s : students) {
            management.addStudent(s);
        }

        for (Book b : books) {
            management.addNewBook(
                    b.getTitle(),
                    b.getAuthor(),
                    b.getIsbn(),
                    b.getCategory(),
                    b.getPrice()
            );
        }

        // Display the first student and book if available
        if (!students.isEmpty()) {
            displayStudent(0);
        }

        if (!books.isEmpty()) {
            displayBook(0);
        }
        updateStatisticsPanel();

    }

    private void loadStudents() {
        try (BufferedReader reader = new BufferedReader(new FileReader("studentsSam.txt"))) {
            int numStudents = Integer.parseInt(reader.readLine().replace(";", ""));
            for (int i = 0; i < numStudents; i++) {
                String[] parts = reader.readLine().split(";");
                String name = parts[0];
                String id = parts[1];
                students.add(new Student(name, id));
            }
        } catch (IOException | NumberFormatException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error reading students file: " + e.getMessage());
        }
    }

    private void loadBooks() {
        try (BufferedReader reader = new BufferedReader(new FileReader("booksSam.txt"))) {
            int numBooks = Integer.parseInt(reader.readLine().replace(";", ""));
            for (int i = 0; i < numBooks; i++) {
                String[] parts = reader.readLine().split(";");
                String title = parts[0];
                String author = parts[1];
                String isbn = parts[2];
                String category = parts[4];

                double price = Double.parseDouble(parts[3]);
                boolean available = Boolean.parseBoolean(parts[5]);
                books.add(new Book(title, author, isbn, price, category, available));
            }
        } catch (IOException | NumberFormatException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error reading books file: " + e.getMessage());
        }
    }

    private void displayStudent(int index) {
        if (index >= 0 && index < students.size()) {
            Student s = students.get(index);
            studenIdField.setText(String.valueOf(s.getAdminNo()));
            nameField.setText(s.getName());
            currentStudentIndex = index;
            studentPanel.setBorder(BorderFactory.createTitledBorder("Student " + (index + 1) + " of " + students.size()));
        }
    }

    private void displayBook(int index) {
        if (index >= 0 && index < books.size()) {
            Book b = books.get(index);
            titleField.setText(b.getTitle());
            authorField.setText(b.getAuthor());
            isbnField.setText(b.getIsbn());
            categoryField.setText(b.getCategory());
            priceField.setText(String.valueOf(b.getPrice()));
            availableField.setText(String.valueOf(b.isAvailable()));
            currentBookIndex = index;
            bookPanel.setBorder(BorderFactory.createTitledBorder("Book " + (index + 1) + " of " + books.size()));

        }
    }

    //student nav
    private void showFirstStudent() {
        if (!students.isEmpty()) {
            displayStudent(0);
        }
    }

    private void showLastStudent() {
        if (!students.isEmpty()) {
            displayStudent(students.size() - 1);
        }
    }

    private void showNextStudent() {
        if (currentStudentIndex < students.size() - 1) {
            displayStudent(currentStudentIndex + 1);
        }
    }

    private void showPreviousStudent() {
        if (currentStudentIndex > 0) {
            displayStudent(currentStudentIndex - 1);
        }
    }

//book nav
    private void showFirstBook() {
        if (!books.isEmpty()) {
            displayBook(0);
        }
    }

    private void showLastBook() {
        if (!books.isEmpty()) {
            displayBook(books.size() - 1);
        }
    }

    private void showNextBook() {
        if (currentBookIndex < books.size() - 1) {
            displayBook(currentBookIndex + 1);
        }
    }

    private void showPreviousBook() {
        if (currentBookIndex > 0) {
            displayBook(currentBookIndex - 1);
        }
    }

    //advanced feature:
    private void updateStatisticsPanel() {
        int availableCount = 0;
        for (Book b : books) {
            if (b.isAvailable()) {
                availableCount++;
            }
        }

        booksAvail.setText(String.valueOf(availableCount));
        studentsEnrolled.setText(String.valueOf(students.size()));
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
        jPanel1 = new javax.swing.JPanel();
        studentPanel = new javax.swing.JPanel();
        nameField = new javax.swing.JTextField();
        studenIdField = new javax.swing.JTextField();
        deleteButton = new javax.swing.JButton();
        createButton = new javax.swing.JButton();
        prevButtonStudent = new javax.swing.JButton();
        nextButtonStudent = new javax.swing.JButton();
        firstButtonStudent = new javax.swing.JButton();
        lastButtonStudent = new javax.swing.JButton();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        bookPanel = new javax.swing.JPanel();
        nextButtonBook = new javax.swing.JButton();
        firstButtonBook = new javax.swing.JButton();
        prevButtonBook = new javax.swing.JButton();
        LastButtonBook = new javax.swing.JButton();
        titleField = new javax.swing.JTextField();
        authorField = new javax.swing.JTextField();
        priceField = new javax.swing.JTextField();
        categoryField = new javax.swing.JTextField();
        availableField = new javax.swing.JTextField();
        addBookButton = new javax.swing.JButton();
        deleteBookButton = new javax.swing.JButton();
        isbnField = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        jPanel3 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        bookRadioButton = new javax.swing.JRadioButton();
        studentRadioButton = new javax.swing.JRadioButton();
        searchInputField = new javax.swing.JTextField();
        searchButton = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        displayResultBox = new javax.swing.JTextArea();
        jLabel11 = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        displayStudentInfoButton = new javax.swing.JButton();
        displayBookInfoButton = new javax.swing.JButton();
        exitButton = new javax.swing.JButton();
        booksBar = new javax.swing.JPanel();
        jLabel13 = new javax.swing.JLabel();
        jLabel14 = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        studentsEnrolled = new javax.swing.JTextArea();
        jScrollPane3 = new javax.swing.JScrollPane();
        booksAvail = new javax.swing.JTextArea();

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 100, Short.MAX_VALUE)
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 100, Short.MAX_VALUE)
        );

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setBackground(new java.awt.Color(204, 255, 255));
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowClosing(java.awt.event.WindowEvent evt) {
                formWindowClosing(evt);
            }
        });

        studentPanel.setBorder(javax.swing.BorderFactory.createTitledBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED), "Student 1 of 3", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 1, 12))); // NOI18N

        nameField.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                nameFieldActionPerformed(evt);
            }
        });

        studenIdField.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                studenIdFieldActionPerformed(evt);
            }
        });

        deleteButton.setText("Delete");
        deleteButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                deleteButtonActionPerformed(evt);
            }
        });

        createButton.setText("Create");
        createButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                createButtonActionPerformed(evt);
            }
        });

        prevButtonStudent.setText("Previous");
        prevButtonStudent.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                prevButtonStudentActionPerformed(evt);
            }
        });

        nextButtonStudent.setText("Next");
        nextButtonStudent.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                nextButtonStudentActionPerformed(evt);
            }
        });

        firstButtonStudent.setText("First");
        firstButtonStudent.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                firstButtonStudentActionPerformed(evt);
            }
        });

        lastButtonStudent.setText("Last");
        lastButtonStudent.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                lastButtonStudentActionPerformed(evt);
            }
        });

        jLabel3.setText("Name:");

        jLabel4.setText("Student ID:");

        javax.swing.GroupLayout studentPanelLayout = new javax.swing.GroupLayout(studentPanel);
        studentPanel.setLayout(studentPanelLayout);
        studentPanelLayout.setHorizontalGroup(
            studentPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(studentPanelLayout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addGroup(studentPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(studentPanelLayout.createSequentialGroup()
                        .addGroup(studentPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel3)
                            .addComponent(jLabel4))
                        .addGap(43, 43, 43)
                        .addGroup(studentPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(nameField, javax.swing.GroupLayout.DEFAULT_SIZE, 155, Short.MAX_VALUE)
                            .addComponent(studenIdField))
                        .addGap(41, 41, 41)
                        .addGroup(studentPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(createButton)
                            .addComponent(deleteButton)))
                    .addGroup(studentPanelLayout.createSequentialGroup()
                        .addGap(8, 8, 8)
                        .addComponent(prevButtonStudent)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(nextButtonStudent)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(firstButtonStudent)
                        .addGap(9, 9, 9)
                        .addComponent(lastButtonStudent)))
                .addContainerGap(17, Short.MAX_VALUE))
        );
        studentPanelLayout.setVerticalGroup(
            studentPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(studentPanelLayout.createSequentialGroup()
                .addGap(19, 19, 19)
                .addGroup(studentPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(nameField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(createButton)
                    .addComponent(jLabel3))
                .addGroup(studentPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(studentPanelLayout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(studentPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(studenIdField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel4))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, studentPanelLayout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 8, Short.MAX_VALUE)
                        .addComponent(deleteButton)
                        .addGap(18, 18, 18)))
                .addGroup(studentPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(prevButtonStudent)
                    .addComponent(nextButtonStudent)
                    .addComponent(firstButtonStudent)
                    .addComponent(lastButtonStudent))
                .addGap(46, 46, 46))
        );

        bookPanel.setBorder(javax.swing.BorderFactory.createTitledBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED), "Book 1 of 5", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 1, 12))); // NOI18N

        nextButtonBook.setText("Next");
        nextButtonBook.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                nextButtonBookActionPerformed(evt);
            }
        });

        firstButtonBook.setText("First");
        firstButtonBook.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                firstButtonBookActionPerformed(evt);
            }
        });

        prevButtonBook.setText("Previous");
        prevButtonBook.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                prevButtonBookActionPerformed(evt);
            }
        });

        LastButtonBook.setText("Last");
        LastButtonBook.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                LastButtonBookActionPerformed(evt);
            }
        });

        titleField.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                titleFieldActionPerformed(evt);
            }
        });

        authorField.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                authorFieldActionPerformed(evt);
            }
        });

        priceField.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                priceFieldActionPerformed(evt);
            }
        });

        categoryField.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                categoryFieldActionPerformed(evt);
            }
        });

        availableField.setEditable(false);
        availableField.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                availableFieldActionPerformed(evt);
            }
        });

        addBookButton.setText("Add New Book");
        addBookButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                addBookButtonActionPerformed(evt);
            }
        });

        deleteBookButton.setText("Delete Book");
        deleteBookButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                deleteBookButtonActionPerformed(evt);
            }
        });

        isbnField.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                isbnFieldActionPerformed(evt);
            }
        });

        jLabel5.setText("Title:");

        jLabel6.setText("Author:");

        jLabel7.setText("ISBN:");

        jLabel8.setText("Category:");

        jLabel9.setText("Price:");

        jLabel10.setText("Available:");

        javax.swing.GroupLayout bookPanelLayout = new javax.swing.GroupLayout(bookPanel);
        bookPanel.setLayout(bookPanelLayout);
        bookPanelLayout.setHorizontalGroup(
            bookPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(bookPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(bookPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(bookPanelLayout.createSequentialGroup()
                        .addGroup(bookPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addComponent(addBookButton, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, bookPanelLayout.createSequentialGroup()
                                .addComponent(prevButtonBook)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(nextButtonBook)))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(bookPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addGroup(bookPanelLayout.createSequentialGroup()
                                .addComponent(firstButtonBook)
                                .addGap(9, 9, 9)
                                .addComponent(LastButtonBook))
                            .addComponent(deleteBookButton, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                    .addGroup(bookPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                        .addGroup(bookPanelLayout.createSequentialGroup()
                            .addComponent(jLabel5)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(titleField, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(javax.swing.GroupLayout.Alignment.LEADING, bookPanelLayout.createSequentialGroup()
                            .addGroup(bookPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(jLabel6)
                                .addComponent(jLabel8)
                                .addComponent(jLabel9))
                            .addGap(28, 28, 28)
                            .addGroup(bookPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(isbnField, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(authorField, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(priceField, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(categoryField, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(availableField, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE))))
                    .addComponent(jLabel10)
                    .addComponent(jLabel7))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        bookPanelLayout.setVerticalGroup(
            bookPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, bookPanelLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(bookPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(titleField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel5))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(bookPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(authorField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel6))
                .addGap(6, 6, 6)
                .addGroup(bookPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(isbnField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel7))
                .addGap(6, 6, 6)
                .addGroup(bookPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(priceField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel9))
                .addGap(12, 12, 12)
                .addGroup(bookPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(categoryField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel8))
                .addGap(6, 6, 6)
                .addGroup(bookPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(availableField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel10))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(bookPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(addBookButton)
                    .addComponent(deleteBookButton))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(bookPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(prevButtonBook)
                    .addComponent(nextButtonBook)
                    .addComponent(firstButtonBook)
                    .addComponent(LastButtonBook)))
        );

        jPanel3.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel1.setText("Search:");

        buttonGroup1.add(bookRadioButton);
        bookRadioButton.setText("By Book");
        bookRadioButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                bookRadioButtonActionPerformed(evt);
            }
        });

        buttonGroup1.add(studentRadioButton);
        studentRadioButton.setText("By Student");

        searchButton.setText("Search");
        searchButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                searchButtonActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel1)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(searchInputField, javax.swing.GroupLayout.PREFERRED_SIZE, 219, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addComponent(studentRadioButton, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(bookRadioButton, javax.swing.GroupLayout.PREFERRED_SIZE, 103, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(searchButton))))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(studentRadioButton)
                    .addComponent(bookRadioButton))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(searchInputField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(searchButton)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel2.setText("Search:");

        displayResultBox.setEditable(false);
        displayResultBox.setColumns(20);
        displayResultBox.setRows(5);
        jScrollPane1.setViewportView(displayResultBox);

        jLabel11.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel11.setText("Student And Book Management ");

        displayStudentInfoButton.setText("Display Student Info");
        displayStudentInfoButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                displayStudentInfoButtonActionPerformed(evt);
            }
        });

        displayBookInfoButton.setText("displayBookInfoButton");
        displayBookInfoButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                displayBookInfoButtonActionPerformed(evt);
            }
        });

        exitButton.setText("Exit");
        exitButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                exitButtonActionPerformed(evt);
            }
        });

        booksBar.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Library Statistics:", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 1, 12))); // NOI18N

        jLabel13.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel13.setText("Current Books Available:");

        jLabel14.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel14.setText("Student Enrolled:");

        studentsEnrolled.setColumns(20);
        studentsEnrolled.setRows(5);
        jScrollPane2.setViewportView(studentsEnrolled);

        booksAvail.setColumns(20);
        booksAvail.setRows(5);
        jScrollPane3.setViewportView(booksAvail);

        javax.swing.GroupLayout booksBarLayout = new javax.swing.GroupLayout(booksBar);
        booksBar.setLayout(booksBarLayout);
        booksBarLayout.setHorizontalGroup(
            booksBarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(booksBarLayout.createSequentialGroup()
                .addGap(40, 40, 40)
                .addGroup(booksBarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 138, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel13))
                .addGap(39, 39, 39)
                .addGroup(booksBarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 138, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel14))
                .addContainerGap(18, Short.MAX_VALUE))
        );
        booksBarLayout.setVerticalGroup(
            booksBarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(booksBarLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(booksBarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel13)
                    .addComponent(jLabel14))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(booksBarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jScrollPane2, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(20, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(exitButton, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(booksBar, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(displayStudentInfoButton, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(displayBookInfoButton, javax.swing.GroupLayout.PREFERRED_SIZE, 185, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap())
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(displayStudentInfoButton)
                    .addComponent(displayBookInfoButton, javax.swing.GroupLayout.Alignment.TRAILING))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(exitButton)
                .addGap(18, 18, 18)
                .addComponent(booksBar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(18, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel11)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(studentPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(43, 43, 43))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(bookPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addGap(61, 61, 61)))
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(jScrollPane1)
                                    .addComponent(jLabel2)
                                    .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(149, 149, 149))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addGap(56, 56, 56)))
                        .addGap(6, 6, 6))))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addComponent(jLabel11, javax.swing.GroupLayout.DEFAULT_SIZE, 27, Short.MAX_VALUE)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(studentPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(bookPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(24, 24, 24)
                        .addComponent(jLabel2)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 121, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(114, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void displayStudentInfoButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_displayStudentInfoButtonActionPerformed
        // TODO add your handling code here:
// Get the text entered by the user in the search field and trim any extra spaces
        String searchTerm = searchInputField.getText().trim();

        // If the search field is empty, display a message and exit
        if (searchTerm.isEmpty()) {
            displayResultBox.setText("Please enter a student name.");
            return;
        }

        // Use the management object to search for a student by name
        Student foundStudent = management.getStudentByName(searchTerm);

        // If student is found, display their ID and name in the GUI fields
        if (foundStudent != null) {
            studenIdField.setText(foundStudent.getAdminNo());
            nameField.setText(foundStudent.getName());
        } else {
            // If not found, display a "not found" message
            displayResultBox.setText("Student not found.");
        }
    }//GEN-LAST:event_displayStudentInfoButtonActionPerformed

    private void displayBookInfoButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_displayBookInfoButtonActionPerformed
        // TODO add your handling code here:
        // Get the book title entered by the user
        String searchTerm = searchInputField.getText().trim();

        // If empty, prompt user to enter a title
        if (searchTerm.isEmpty()) {
            displayResultBox.setText("Please enter a book title to display.");
            return;
        }

        // Use the management object to find a book by its title
        Book b = management.getBookByTitle(searchTerm);

        if (b != null) {
            // If found, populate all book fields in the GUI
            titleField.setText(b.getTitle());
            authorField.setText(b.getAuthor());
            isbnField.setText(b.getIsbn());
            categoryField.setText(b.getCategory());
            priceField.setText(String.valueOf(b.getPrice()));
            availableField.setText(String.valueOf(b.isAvailable()));

            // Show confirmation that the book info is displayed
            displayResultBox.setText("Book information displayed in the panel.");
        } else {
            // If not found, display an error message
            displayResultBox.setText("No book found with the title: " + searchTerm);
        }
    }//GEN-LAST:event_displayBookInfoButtonActionPerformed

    private void exitButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_exitButtonActionPerformed
        // TODO add your handling code here:
// Ask user for confirmation before exiting
        int confirm = JOptionPane.showConfirmDialog(this,
                "Are you sure you want to exit?",
                "Exit Confirmation",
                JOptionPane.YES_NO_OPTION);

        // If user confirms, save all data and exit
        if (confirm == JOptionPane.YES_OPTION) {
            management.saveStudentsToFile("studentsSam.txt"); // Save student data
            management.saveBooksToFile("booksSam.txt");       // Save book data

            // Show goodbye message
            JOptionPane.showMessageDialog(this,
                    "Program Terminate Thank you",
                    "Exit",
                    JOptionPane.INFORMATION_MESSAGE);

            System.exit(0); // Close the program
        }
    }//GEN-LAST:event_exitButtonActionPerformed

    private void bookRadioButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bookRadioButtonActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_bookRadioButtonActionPerformed

    private void nameFieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_nameFieldActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_nameFieldActionPerformed

    private void createButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_createButtonActionPerformed
        // TODO add your handling code here:
        // Read student name and ID from text fields
        String name = nameField.getText();
        String id = studenIdField.getText();

        // Create new Student object
        Student newStudent = new Student(name, id);

        // Attempt to add student via management object (handles validation)
        String result = management.addStudent(newStudent);

        if (result.equals("success")) {
            // If successful, add to GUI list and update statistics
            students.add(newStudent);
            updateStatisticsPanel();

            // Notify user
            JOptionPane.showMessageDialog(this, "Student added successfully.");
        } else {
            // If validation fails, show error message
            JOptionPane.showMessageDialog(this, result, "Validation Error", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_createButtonActionPerformed

    private void prevButtonStudentActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_prevButtonStudentActionPerformed
        // TODO add your handling code here:
        showPreviousStudent();

    }//GEN-LAST:event_prevButtonStudentActionPerformed

    private void nextButtonStudentActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_nextButtonStudentActionPerformed
        // TODO add your handling code here:
        showNextStudent();

    }//GEN-LAST:event_nextButtonStudentActionPerformed

    private void firstButtonStudentActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_firstButtonStudentActionPerformed
        // TODO add your handling code here:
        showFirstStudent();
        JOptionPane.showMessageDialog(
                null,
                "This is the first student!",
                "First student!",
                JOptionPane.INFORMATION_MESSAGE);

    }//GEN-LAST:event_firstButtonStudentActionPerformed

    private void lastButtonStudentActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_lastButtonStudentActionPerformed
        // TODO add your handling code here:
        showLastStudent();
        JOptionPane.showMessageDialog(
                null,
                "This is the last student!",
                "last student!",
                JOptionPane.INFORMATION_MESSAGE);


    }//GEN-LAST:event_lastButtonStudentActionPerformed

    private void prevButtonBookActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_prevButtonBookActionPerformed
        // TODO add your handling code here:
        showPreviousBook();

    }//GEN-LAST:event_prevButtonBookActionPerformed

    private void nextButtonBookActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_nextButtonBookActionPerformed
        // TODO add your handling code here:
        showNextBook();

    }//GEN-LAST:event_nextButtonBookActionPerformed

    private void firstButtonBookActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_firstButtonBookActionPerformed
        // TODO add your handling code here:
        showFirstBook();
        JOptionPane.showMessageDialog(
                null,
                "This is the first book!",
                "First Book!",
                JOptionPane.INFORMATION_MESSAGE);

    }//GEN-LAST:event_firstButtonBookActionPerformed

    private void LastButtonBookActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_LastButtonBookActionPerformed
        // TODO add your handling code here:
        showLastBook();
        JOptionPane.showMessageDialog(
                null,
                "This is the last book!",
                "Last Book!",
                JOptionPane.INFORMATION_MESSAGE);
    }//GEN-LAST:event_LastButtonBookActionPerformed

    private void titleFieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_titleFieldActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_titleFieldActionPerformed

    private void authorFieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_authorFieldActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_authorFieldActionPerformed

    private void priceFieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_priceFieldActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_priceFieldActionPerformed

    private void categoryFieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_categoryFieldActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_categoryFieldActionPerformed

    private void availableFieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_availableFieldActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_availableFieldActionPerformed

    private void addBookButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_addBookButtonActionPerformed
        // TODO add your handling code here:
        // Read book details from GUI fields
        String title = titleField.getText();
        String author = authorField.getText();
        String isbn = isbnField.getText();
        String priceText = priceField.getText();
        String category = categoryField.getText();

        double price = 0;
        try {
            // Convert price text to double, if invalid show error
            price = Double.parseDouble(priceText);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Price must be a valid number.");
            return;
        }

        // Add new book via management object (handles validation)
        String result = management.addNewBook(title, author, isbn, category, price);

        if (result.equalsIgnoreCase("SUCCESS")) {
            // If successful, create Book object and add to list
            Book newBook = new Book(title, author, isbn, price, category, true);
            books.add(newBook);

            // Display newly added book in GUI
            currentBookIndex = books.size() - 1;
            displayBook(currentBookIndex);
            updateStatisticsPanel();

            // Notify user
            JOptionPane.showMessageDialog(this, "Book added successfully!");
        } else {
            // If validation fails, show error
            JOptionPane.showMessageDialog(this, result);
        }
    }//GEN-LAST:event_addBookButtonActionPerformed

    private void deleteBookButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_deleteBookButtonActionPerformed
        // TODO add your handling code here:
        // Get the ISBN of the book to delete from the text field
        String isbnToDelete = isbnField.getText().trim();

        // Attempt deletion through the management object (handles validation)
        String result = management.deleteBook(isbnToDelete);

        if (result.equalsIgnoreCase("SUCCESS")) {
            // Remove book from GUI list
            for (int i = 0; i < books.size(); i++) {
                if (books.get(i).getIsbn().equalsIgnoreCase(isbnToDelete)) {
                    books.remove(i);
                    break; // Exit loop after removing
                }
            }

            updateStatisticsPanel(); // Update statistics after deletion

            JOptionPane.showMessageDialog(this, "Book deleted successfully.");

            // Display next book or clear fields if list is empty
            if (!books.isEmpty()) {
                int newIndex = Math.min(currentBookIndex, books.size() - 1);
                displayBook(newIndex);
            } else {
                // Clear all fields if no books left
                isbnField.setText("");
                titleField.setText("");
                authorField.setText("");
                categoryField.setText("");
                availableField.setText("");
            }
        } else {
            // Show error if deletion fails
            JOptionPane.showMessageDialog(this, result, "Error", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_deleteBookButtonActionPerformed

    private void isbnFieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_isbnFieldActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_isbnFieldActionPerformed

    private void studenIdFieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_studenIdFieldActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_studenIdFieldActionPerformed

    private void deleteButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_deleteButtonActionPerformed
        // TODO add your handling code here:
        // Get the student ID to delete
        String idToDelete = studenIdField.getText().trim();

        // Attempt deletion via management object
        String result = management.deleteStudent(idToDelete);

        if (result.equals("success")) {
            // Remove student from GUI list
            for (int i = 0; i < students.size(); i++) {
                if (students.get(i).getAdminNo().equalsIgnoreCase(idToDelete)) {
                    students.remove(i);
                    break; // Exit after removing
                }
            }

            updateStatisticsPanel(); // Update student count

            JOptionPane.showMessageDialog(this, "Student deleted successfully.");

            // Show next student or clear fields if list is empty
            if (!students.isEmpty()) {
                int newIndex = Math.min(currentStudentIndex, students.size() - 1);
                displayStudent(newIndex);
            } else {
                studenIdField.setText("");
                nameField.setText("");
            }
        } else {
            // Show error if deletion fails
            JOptionPane.showMessageDialog(this, result, "Error", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_deleteButtonActionPerformed

    private void searchButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_searchButtonActionPerformed
        // TODO add your handling code here:
        // Get the search term from input field
        String searchTerm = searchInputField.getText().trim();

        if (searchTerm.isEmpty()) {
            displayResultBox.setText("Please enter a search term.");
            return;
        }

        // Check which radio button is selected
        if (studentRadioButton.isSelected()) {
            // Search for student by name
            String result = management.searchStudentByName(searchTerm);
            displayResultBox.setText(result);
        } else if (bookRadioButton.isSelected()) {
            // Search for book by title
            String result = management.searchBookByTitle(searchTerm);
            displayResultBox.setText(result);
        } else {
            // Prompt user to select search type
            displayResultBox.setText("Please select 'Search by Student' or 'Search by Book'.");
        }
    }//GEN-LAST:event_searchButtonActionPerformed

    private void formWindowClosing(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowClosing
        // TODO add your handling code here:
        // Ask user for confirmation before closing window
        int confirm = JOptionPane.showConfirmDialog(this,
                "Are you sure you want to exit?",
                "Exit Confirmation",
                JOptionPane.YES_NO_OPTION);

        if (confirm == JOptionPane.YES_OPTION) {
            // Save students and books before closing
            management.saveStudentsToFile("students.txt");
            management.saveBooksToFile("books.txt");

            // Show goodbye message
            JOptionPane.showMessageDialog(this,
                    "Program Terminate Thank you",
                    "Exit",
                    JOptionPane.INFORMATION_MESSAGE);

            System.exit(0); // Close the application
        }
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
            java.util.logging.Logger.getLogger(StudentBookFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(StudentBookFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(StudentBookFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(StudentBookFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new StudentBookFrame().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton LastButtonBook;
    private javax.swing.JButton addBookButton;
    private javax.swing.JTextField authorField;
    private javax.swing.JTextField availableField;
    private javax.swing.JPanel bookPanel;
    private javax.swing.JRadioButton bookRadioButton;
    private javax.swing.JTextArea booksAvail;
    private javax.swing.JPanel booksBar;
    private javax.swing.ButtonGroup buttonGroup1;
    private javax.swing.JTextField categoryField;
    private javax.swing.JButton createButton;
    private javax.swing.JButton deleteBookButton;
    private javax.swing.JButton deleteButton;
    private javax.swing.JButton displayBookInfoButton;
    private javax.swing.JTextArea displayResultBox;
    private javax.swing.JButton displayStudentInfoButton;
    private javax.swing.JButton exitButton;
    private javax.swing.JButton firstButtonBook;
    private javax.swing.JButton firstButtonStudent;
    private javax.swing.JTextField isbnField;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JButton lastButtonStudent;
    private javax.swing.JTextField nameField;
    private javax.swing.JButton nextButtonBook;
    private javax.swing.JButton nextButtonStudent;
    private javax.swing.JButton prevButtonBook;
    private javax.swing.JButton prevButtonStudent;
    private javax.swing.JTextField priceField;
    private javax.swing.JButton searchButton;
    private javax.swing.JTextField searchInputField;
    private javax.swing.JTextField studenIdField;
    private javax.swing.JPanel studentPanel;
    private javax.swing.JRadioButton studentRadioButton;
    private javax.swing.JTextArea studentsEnrolled;
    private javax.swing.JTextField titleField;
    // End of variables declaration//GEN-END:variables
}
