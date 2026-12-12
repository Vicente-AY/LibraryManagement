package org.example.CRUD;

import jakarta.persistence.EntityManager;
import org.example.model.Book;
import org.example.model.Loan;
import org.example.model.Member;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class Update {

    public static void updateBook(EntityManager em, Scanner input){

        System.out.println("Enter Book's ID to modify");
        Integer book_id = input.nextInt();
        input.nextLine();

        Book book = em.find(Book.class, book_id);
        if(book == null){
            System.out.println("Book not found");
            return;
        }

        System.out.println("Enter the Book's new Title");
        String title = input.nextLine();

        System.out.println("Enter the Book's new Author");
        String author = input.nextLine();

        System.out.println("Enter the Book's new Available copies");
        Integer copies = input.nextInt();

        System.out.println("Enter the Book's new pages");
        Integer pages = input.nextInt();

        book.setTitle(title);
        book.setAuthor(author);
        book.setNum_copies(copies);
        book.setNum_pages(pages);

        em.persist(book);

        System.out.println("Book updated successfully");

    }

    public static void updateMember(EntityManager em, Scanner input){

        System.out.println("Enter Member's ID to modify");
        Integer member_id = input.nextInt();
        input.nextLine();

        Member member = em.find(Member.class, member_id);
        if(member == null){
            System.out.println("Member not found");
            return;
        }

        System.out.println("Enter the Member's new Name");
        String name = input.nextLine();

        System.out.println("Enter the Member's new Surname");
        String surname = input.nextLine();

        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        System.out.println("Enter the Member's new Birthdate (dd/MM/yyyy)");
        LocalDate birthdate = LocalDate.parse(input.nextLine().trim(), fmt);

        System.out.println("Enter the Member's new phone");
        String pages = input.nextLine();

        member.setFirst_name(name);
        member.setLast_name(surname);
        member.setBirth_date(birthdate);
        member.setPhone(pages);

        em.persist(member);

        System.out.println("Member updated successfully");
    }

    public static void updateLoan(EntityManager em, Scanner input){

        System.out.println("Enter Loan's ID to modify");
        Integer loan_id = input.nextInt();
        input.nextLine();

        Loan loan = em.find(Loan.class, loan_id);
        if(loan == null){
            System.out.println("Loan not found");
            return;
        }

        System.out.println("Enter the new Loan Book Id");
        Integer book_id = input.nextInt();

        Book book = em.find(Book.class, book_id);
        if(book == null){
            System.out.println("Book not found");
            return;
        }

        System.out.println("Enter the new Loan's Member ID");
        int  member_id = input.nextInt();

        Member member = em.find(Member.class, member_id);
        if(member == null){
            System.out.println("Member not found");
            return;
        }

        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        System.out.println("Enter the Loan's new Start Date (dd/MM/yyyy)");
        LocalDate start = LocalDate.parse(input.nextLine().trim(), fmt);

        System.out.println("Enter the Loan's new End Date (dd/MM/yyyy)");
        LocalDate end = LocalDate.parse(input.nextLine().trim(), fmt);

        loan.setBook(book);
        loan.setMember(member);
        loan.setLoan_start_date(start);
        loan.setLoan_end_date(end);

        em.persist(loan);

        System.out.println("Loan updated successfully");

    }
}
