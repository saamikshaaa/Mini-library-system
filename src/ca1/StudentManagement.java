/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ca1;

import java.awt.Font;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;

/**
 *
 * @author Samiksha vishnuprasad, DIT/FT/2A/02, P2436625
 */

public class StudentManagement {
    //BookManagement bm = new BookManagement();
    //ArrayList<Student> studentsArrayList = new ArrayList<>();
    //Book[] allBooks = bm.getBooks();    //get books from book array in book management
    
    StudentManagement(){
        
//        // populating studentArrayList (aka. sample data)
//        if (studentsArrayList.isEmpty()) { // ensures no duplication of data
//            studentsArrayList.add(new Student("mikaela noble", "p1234567", new Book[] { allBooks[1], allBooks[4] })); 
//            studentsArrayList.add(new Student("miguel noble", "p2438475", new Book[] { allBooks[0] }));
//            studentsArrayList.add(new Student("maribel noble", "p1947582", new Book[] { allBooks[2] }));
//            studentsArrayList.add(new Student("mike noble", "p1124839", new Book[] { allBooks[3] }));
//            studentsArrayList.add(new Student("joseph tan", "p2293845", new Book[] { allBooks[2], allBooks[3] }));
//            studentsArrayList.add(new Student("paul ling", "p2294039", new Book[] { allBooks[4] }));
//            studentsArrayList.add(new Student("moses man", "p3439584", new Book[] { allBooks[0], allBooks[2], allBooks[3] }));
//            studentsArrayList.add(new Student("rahab wan", "p3343434", new Book[] { allBooks[1], allBooks[3] }));
//        }
    }
    
    public static void main(String args[]){

        StudentManagement sm = new StudentManagement();
        
        // for checking:
        
        //1.
        //sm.displayAllStudents();
        
        //2.
        //sm.searchStudent();

        //3.
        //sm.addStudent();
        
        //4.
        //sm.countAllStudents();
    }

    
    // Display all students   
    public void displayAllStudents() {
        
        // Create a text area to display the output
        JTextArea textArea = new JTextArea();
        
        // Set monospaced font so columns align properly
        textArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        textArea.setEditable(false);

        // StringBuilder used to construct the entire display text
        StringBuilder sb = new StringBuilder();

        // Header row
        sb.append("\nAll Students:\n\n");
        sb.append(String.format("%-5s %-15s %-20s %s\n", "No.", "Admin#", "Name", "Books Borrowed"));
        sb.append("-----------------------------------------------------------------------\n");

        // looping through each student
//        for (int i = 0; i < studentsArrayList.size(); i++) {
//            Student s = studentsArrayList.get(i);
//            Book[] books = s.getBorrowedBooks(); // get books borrowed by student
//            
//            StringBuilder bookList = new StringBuilder();
//            
//            // If books exist, append all titles separated by commas
//            if (books != null && books.length > 0) {
//                for (int j = 0; j < books.length; j++) {
//                    bookList.append(books[j].getTitle());
//                    
//                    // Add comma (unless its the last book)
//                    if (j < books.length - 1) {
//                        // If no books borrowed
//                        bookList.append(", ");
//                    }
//                }
//            } else {
//                bookList.append("");
//            }
//
//            sb.append(String.format("%-5d %-15s %-20s %s\n",
//                    i + 1,
//                    s.getAdminNo(),
//                    s.getName(),
//                    bookList.toString() // books in readable format
//            ));
//        }

        // Set final constructed text into the text area
        textArea.setText(sb.toString());

        // display everything in a scrollable popup window
        JOptionPane.showMessageDialog(
                null,
                new JScrollPane(textArea),
                "Student Records and Borrowed Books",
                JOptionPane.INFORMATION_MESSAGE
        );
    }


    // Search student
    public void searchStudent(){
        
        while (true){
            String input = JOptionPane.showInputDialog(
                        null,
                        "Enter the Student name to search:",
                        "Input",
                        JOptionPane.INFORMATION_MESSAGE
            );

            if (input == null) { // User cancels              
                JOptionPane.showMessageDialog(
                    null,
                    "Redirecting you back to Student Management menu...",
                    "Exit",
                    JOptionPane.INFORMATION_MESSAGE
                );
                return; // to break from search student method
            }
            
            // if input is empty
            if (input.trim().isEmpty()) {
                JOptionPane.showMessageDialog(null, "Name cannot be empty.\nPlease try again", "Error", JOptionPane.ERROR_MESSAGE);
                continue;
            }

            int foundName = 0;
            int[] results = new int[100];

            // looping through each student and comparing with input
//            for (int i=0; i<studentsArrayList.size(); i++) {
//                Student s = studentsArrayList.get(i);
//                // checks if name matches with input OR name contains input
//                if (s.getName().equalsIgnoreCase(input.trim()) || s.getName().toLowerCase().contains(input.trim().toLowerCase())) {
//                    results[foundName] = i; // store index of the matching student in results array
//                    foundName++;            // increment the counter
//                }
//            }
            
            //if no student found
            if (foundName == 0) {
                JOptionPane.showMessageDialog(null, "Cannot find the Student \"" + input + "\" !!", "Error", JOptionPane.ERROR_MESSAGE);
                continue;
            } 

            StringBuilder result = new StringBuilder("Found " + foundName + " student(s):\n\nAdmin#       Name\n");

            for (int i = 0; i < foundName; i++) {
                //Student s = studentsArrayList.get(results[i]);
                //result.append(s.getAdminNo()).append("       ").append(s.getName()).append("\n");
            }

            JOptionPane.showMessageDialog(
                    null,
                    result.toString(),
                    "Search Results",
                    JOptionPane.INFORMATION_MESSAGE
            );

            return;
        }
    }

    
    //add student
    public void addStudent(){
        
        String new_name;
        String new_adminNo;
         
        //Name input and validation
        while (true) {
            new_name = JOptionPane.showInputDialog(
                null,
                "Enter the new Student full name:",
                "Input",
                JOptionPane.INFORMATION_MESSAGE
            );

            if (new_name == null) { // user cancels
                JOptionPane.showMessageDialog(
                    null,
                    "Redirecting you back to Student Management menu...",
                    "Exit",
                    JOptionPane.INFORMATION_MESSAGE
                );
                return;
            }

            String validate_name = new_name.trim();

            // name cannot be empty
            if (validate_name.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Name cannot be empty, please enter a valid name.", "Error", JOptionPane.ERROR_MESSAGE);
                continue;
            }
            // name must only contain letters and spaces
            if (!validate_name.matches("[a-zA-Z ]+")) {
                JOptionPane.showMessageDialog(null, "Name must only contain letters and spaces, please enter a valid name.", "Error", JOptionPane.ERROR_MESSAGE);
                continue;
            }
            
            break; 
        }

        // Admin number input and validation
        while (true) {
            new_adminNo = JOptionPane.showInputDialog(
                null,
                "Enter the new Student admin number:",
                "Input",
                JOptionPane.INFORMATION_MESSAGE
            );

            if (new_adminNo == null) { // user cancels
                JOptionPane.showMessageDialog(
                    null,
                    "Redirecting you back to Student Management menu...",
                    "Exit",
                    JOptionPane.INFORMATION_MESSAGE
                );
                return;
            }

            String validate_adminNo = new_adminNo.trim();

            // admin number cannot be empty
            if (validate_adminNo.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Admin number cannot be empty, please enter a valid admin number.", "Error", JOptionPane.ERROR_MESSAGE);
                continue;
            }           
            // admin number must start with p and 7 digits
            if (!validate_adminNo.matches("[Pp]\\d{7}")) {
                JOptionPane.showMessageDialog(null, "Invalid format. It must start with 'p' followed by exactly 7 digits.\nPlease enter a valid admin number.", "Error", JOptionPane.ERROR_MESSAGE);
                continue;
            }
            
            // admin number must be unique (no duplicates)
            boolean isDuplicate = false;

//            for (Student s : studentsArrayList) {
//                if (s.getAdminNo().equalsIgnoreCase(validate_adminNo)) {
//                    isDuplicate = true;
//                    break; // break for loop
//                }
//            }

            if (isDuplicate) {
                JOptionPane.showMessageDialog(
                    null,
                    "A student with this admin number already exists.\nPlease try again.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
                );
                continue;
            }

            break; 
        }
       
        // add student into array
        //studentsArrayList.add(new Student(new_name, new_adminNo.toLowerCase()));
        
        // display success message
        JOptionPane.showMessageDialog(
            null,
            "Student added",
            "Message",
            JOptionPane.INFORMATION_MESSAGE
        );
    }
    
    //count all students
    public void countAllStudents(){
        //int totalStudents = studentsArrayList.size(); 
        
//        JOptionPane.showMessageDialog(
//            null,
//            "Total Number of Students: " + totalStudents,
//            "Total Number of Students",
//            JOptionPane.INFORMATION_MESSAGE
//        );
    }
}