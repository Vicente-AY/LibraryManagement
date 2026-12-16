package org.example.model;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "books")
public class Book {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "book_id")
    private Integer book_id;

    @Column(name = "title", length = 120, nullable = false)
    private String title;

    @Column(name= "num_copies", nullable = false)
    private Integer num_copies;

    @Column(name = "author", length = 120, nullable = false)
    private String author;

    @Column(name = "num_pages", nullable = false)
    private Integer num_pages;

    @OneToMany(mappedBy = "book", cascade = CascadeType.ALL)
    private List<Loan> loans = new ArrayList<Loan>();

    //Constructores

    public Book(){}

    public Book(Integer book_id, String title, Integer num_copies, String author, Integer num_pages){

        this.book_id = book_id;
        this.title = title;
        this.num_copies = num_copies;
        this.author = author;
        this.num_pages = num_pages;

    }

    @Override
    public String toString(){
        return "Book ID: " + book_id + " Title: " + title + " Number available copies: " + num_copies + " Author: " + author + " Number of pages: " + num_pages;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Book other)) return false;
        return book_id != null && book_id.equals(other.book_id);
    }

    @Override
    public int hashCode() {
        return getClass().hashCode();
    }

    //Getters y setters

    public Integer getBook_id(){
        return book_id;
    }
    public void setBook_id(Integer book_id){
        this.book_id = book_id;
    }
    public String getTitle(){
        return title;
    }
    public void setTitle(String title){
        this.title = title;
    }
    public Integer getNum_copies(){
        return num_copies;
    }
    public void setNum_copies(Integer num_copies){
        this.num_copies = num_copies;
    }
    public String getAuthor(){
        return author;
    }
    public void setAuthor(String author){
        this.author = author;
    }
    public Integer getNum_pages(){
        return num_pages;
    }
    public void setNum_pages(Integer num_pages){
        this.num_pages = num_pages;
    }
    public List<Loan> getLoans(){
        return loans;
    }
    public void setLoans(List<Loan> loans){
        this.loans = loans;
    }

}
