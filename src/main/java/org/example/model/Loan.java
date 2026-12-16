package org.example.model;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name = "loans")
public class Loan {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "loan_id")
    private Integer loan_id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "book_id", nullable = false, foreignKey = @ForeignKey(name = "book_id"))
    private Book book;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "member_num", nullable = false, foreignKey = @ForeignKey(name = "member_num"))
    private Member member;

    @Column(name = "loan_start_date", nullable = false)
    private LocalDate loan_start_date;

    @Column(name = "loan_end_date", nullable = false)
    private LocalDate loan_end_date;

    //Constructores

    public Loan() {}

    public Loan(Integer loan_id, Book book, Member member, LocalDate loan_start_date, LocalDate loan_end_date){

        this.loan_id = loan_id;
        this.book = book;
        this.member = member;
        this.loan_start_date = loan_start_date;
        this.loan_end_date = loan_end_date;

    }

    /*
    @Override
    public String toString(){
        return "Loan ID: " + loan_id + " Book title: " + book.getTitle() + " Loaned Member: " + member.getFirst_name() + " Loaned Start/End dates " + loan_start_date + "/" + loan_end_date;
    }
    */

    @Override
    public String toString() {
        return "Loan ID: " + loan_id + " | Start date: " + loan_start_date + " | End date: " + loan_end_date;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Loan other)) return false;
        return loan_id != null && loan_id.equals(other.loan_id);
    }

    @Override
    public int hashCode() {
        return getClass().hashCode();
    }


    //Getters y setters

    public Integer getLoan_id(){
        return loan_id;
    }
    public void setLoan_id(Integer loan_id){
        this.loan_id = loan_id;
    }
    public Book getBook(){
        return book;
    }
    public void setBook(Book book){
        this.book = book;
    }
    public Member getMember(){
        return member;
    }
    public void setMember(Member member){
        this.member = member;
    }
    public LocalDate getLoan_start_date(){
        return loan_start_date;
    }
    public void setLoan_start_date(LocalDate loan_start_date){
        this.loan_start_date = loan_start_date;
    }
    public LocalDate getLoan_end_date(){
        return loan_end_date;
    }
    public void setLoan_end_date(LocalDate loan_end_date){
        this.loan_end_date = loan_end_date;
    }

}
