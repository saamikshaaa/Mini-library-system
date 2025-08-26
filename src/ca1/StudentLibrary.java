/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ca1;

import java.util.Scanner;
import javax.swing.JOptionPane;

/**
 *
 * @author Mikaela Noble, DIT/FT/2A/02, P2429692
 * @author Samiksha vishnuprasad, DIT/FT/2A/02, P2436625
 */

public class StudentLibrary {
 
    public static void main(String[] args) {
 
        int input;
 
        while (true) {
            String str_input = mainMenu();
 
            if (str_input == null) { // User cancels (presses cancel/x button)             
                JOptionPane.showMessageDialog(
                        null,
                        "Program terminated.\nThank you.",
                        "Exit",
                        JOptionPane.INFORMATION_MESSAGE
                );
                break;
            }
 
            try {
                input = Integer.parseInt(str_input);
            } catch (NumberFormatException e) { // when input is not a number
                JOptionPane.showMessageDialog(
                        null,
                        "Invalid choice. Please enter 1, 2, or 3.",
                        "Error",
                        JOptionPane.ERROR_MESSAGE
                );
                continue;
            }
 
            if (input == 3) {
                JOptionPane.showMessageDialog(
                        null,
                        "Program Terminated.\nThank you!", "Message",
                        JOptionPane.INFORMATION_MESSAGE
                );
                break;
            }
 
            switch (input) {
                case 1:
                    StudentManagement();
                    break;
                case 2:
                    BooksManagement();
                    break;
                default:
                    JOptionPane.showMessageDialog(
                            null,
                            "Invalid choice. Please enter 1, 2, or 3.",
                            "Error",
                            JOptionPane.ERROR_MESSAGE
                    );
            }
        }
    }
 
    // main menu method
    public static String mainMenu() {
        return JOptionPane.showInputDialog(
                null,
                "Enter your option:\n\n"
                + "1. Student Management\n"
                + "2. Books in Library\n"
                + "3. Exit\n\n"
                + "Enter your choice (1-3):",
                "Mini Library System",
                JOptionPane.INFORMATION_MESSAGE
        );
    }
 
    //Student Management menu method
    public static String studentManagement_menu() {
        return JOptionPane.showInputDialog(
                    null,
                    "1. Display all students\n"
                    + "2. Search student by name\n"
                    + "3. Add new student\n"
                    + "4. Display total number of students\n"
                    + "5. Exit\n\n"
                    + "Enter your choice (1-5):",
                    "Mini Library System - Student Management",
                    JOptionPane.INFORMATION_MESSAGE
        );
    }
 
    // Book Management menu method
    public static String bookManagement_menu() {
        return JOptionPane.showInputDialog(
                null,
                "1. Display all books\n"
                + "2. Search book by title\n"
                + "3. Add new book\n"
                + "4. Display total book costs\n"
                + "5. Exit\n\n"
                + "Enter your choice (1-5):",
                "Mini Library System - Book Management",
                JOptionPane.INFORMATION_MESSAGE
        );
    }
 
    //Student Management method
    public static void StudentManagement() {
 
        //StudentManagement studentManager = new StudentManagement(); 
        int input;
 
        while (true) {            
            // displays student management menu
            String str_input = studentManagement_menu();
 
            // when user presses cancel button 
            if (str_input == null) {            
                JOptionPane.showMessageDialog(
                        null,
                        "Redirecting you back to main menu...",
                        "Exit",
                        JOptionPane.INFORMATION_MESSAGE
                );
                break;
            }
 
            // when input is not a number
            try {
                input = Integer.parseInt(str_input);
            } catch (NumberFormatException e) { 
                JOptionPane.showMessageDialog(
                        null,
                        "Invalid choice. Please enter 1-5.",
                        "Error",
                        JOptionPane.ERROR_MESSAGE
                );
                continue;
            }
 
            if (input == 5) {
                break;
            }
 
            switch (input) {
                case 1:
                    //studentManager.displayAllStudents();
                    break;
                case 2:
                    //studentManager.searchStudent();
                    break;
                case 3:
                    //studentManager.addStudent();
                    break;
                case 4:
                    //studentManager.countAllStudents();
                    break;
                default:
                    JOptionPane.showMessageDialog(null,
                            "Invalid choice. Please enter 1 to 5.",
                            "Error",
                            JOptionPane.ERROR_MESSAGE
                    );
            }
        }
    }
 
    //Book Management method
    public static void BooksManagement() {
 
        BookManagement bookManager = new BookManagement();
        int input;
 
        while (true) {
            // displays student management menu
            String str_input = bookManagement_menu();
 
            // when user presses cancel button 
            if (str_input == null) {              
                JOptionPane.showMessageDialog(
                        null,
                        "Redirecting you back to main menu...",
                        "Exit",
                        JOptionPane.INFORMATION_MESSAGE
                );
                break;
            }
 
            // when input is not a number
            try {
                input = Integer.parseInt(str_input);
            } catch (NumberFormatException e) { 
                JOptionPane.showMessageDialog(
                        null,
                        "Invalid choice. Please enter 1-5.",
                        "Error",
                        JOptionPane.ERROR_MESSAGE
                );
                continue;
            }
 
            if (input == 5) {
                break;
            }
 
            switch (input) {
                case 1:
                    bookManager.displayAllBooks();
 
                    break;
                case 2:
                    bookManager.searchBookByTitle();
                    break;
                case 3:
                    bookManager.addNewBook();
                    break;
                case 4:
                    bookManager.displayTotalBookCost();
                    break;
                default:
                    JOptionPane.showMessageDialog(null,
                            "Invalid choice. Please enter 1 to 5.",
                            "Error",
                            JOptionPane.ERROR_MESSAGE
                    );
            }
        }
    }
 
}

    
    

