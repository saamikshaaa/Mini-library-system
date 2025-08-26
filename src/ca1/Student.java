/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ca1;
import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;

/**
 *
* @author Mikaela Noble, DIT/FT/2A/02, P2429692
* Samiksha vishnuprasad, DIT/FT/2A/02, P2436625
 */

public class Student implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    private String name; 
    private String adminNumber; 
    private ArrayList<Book> borrowedBooks;
    
    //constructor
    public Student(String input_name, String admin_no){
        this.name = input_name;
        this.adminNumber = admin_no;
        this.borrowedBooks = new ArrayList<>(); // default: empty
    }
    
    //constructor (for sample data: when adding student that HAS already borrowed books)
    public Student(String name, String admin_no, ArrayList<Book> borrowedBooks) {
        this.name = name;
        this.adminNumber = admin_no;
        this.borrowedBooks = borrowedBooks;
    }
    
    //get methods
    public String getName(){
        return name;
    }
    public String getAdminNo(){
        return adminNumber;
    }
    public ArrayList<Book> getBorrowedBooks() {
        return borrowedBooks;
    }
    
    //set methods
    public void setName(String set_name){
        this.name = set_name;
    }
    public void setAdminNo(String set_adminNo){
       this.adminNumber = set_adminNo;
    }
    public void addBorrowedBook(Book book) {
        borrowedBooks.add(book);
    }
}
