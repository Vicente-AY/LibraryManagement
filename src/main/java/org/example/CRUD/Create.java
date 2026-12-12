package org.example.CRUD;

import jakarta.persistence.EntityManager;
import org.example.model.Book;
import org.example.model.Loan;
import org.example.model.Member;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class Create {

    public static void addBook(EntityManager em, Scanner input){

        System.out.println("Enter the Book's Title");
        String title = input.nextLine();

        System.out.println("Enter the Book's Author");
        String author = input.nextLine();

        System.out.println("Enter the number of copies available for the Book");
        Integer copies = input.nextInt();
        input.nextLine();

        System.out.println("Enter the number of pages of the Book");
        Integer pages = input.nextInt();
        input.nextLine();

        Book book = new Book();
        book.setTitle(title);
        book.setAuthor(author);
        book.setNum_copies(copies);
        book.setNum_pages(pages);

        em.persist(book);

        System.out.println("Book added");

    }

    public static void addMember(EntityManager em, Scanner input){

        System.out.println("Enter the Member´s Name");
        String name = input.nextLine();

        System.out.println("Enter the Member´s Surname");
        String surname = input.nextLine();

        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        System.out.println("Enter the Member´s Birthdate");
        LocalDate birthdate = LocalDate.parse(input.nextLine().trim(), fmt);

        System.out.println("Enter the Member´s phone");
        String phone = input.nextLine();

        Member member = new Member();
        member.setFirst_name(name);
        member.setLast_name(surname);
        member.setBirth_date(birthdate);
        member.setPhone(phone);

        em.persist(member);

        System.out.println("Member added");

    }

    public static void addLoan(EntityManager em, Scanner input){

        System.out.println("Enter the Book's ID");
        Integer book_id = input.nextInt();
        input.nextLine();

        Book book = em.find(Book.class, book_id);
        if(book == null){
            System.out.println("Book not found");
            return;
        }
        if(book.getNum_copies() <= 0){
            System.out.println("Book not available");
            return;
        }

        System.out.println("Enter the Member's ID");
        Integer member_id = input.nextInt();
        input.nextLine();

        Member member = em.find(Member.class, member_id);
        if(member == null){
            System.out.println("Member not found");
            return;
        }

        LocalDate start_date = LocalDate.now();
        LocalDate endDate = start_date.plusDays(14);

        Loan loan = new Loan();
        loan.setBook(book);
        loan.setMember(member);
        loan.setLoan_start_date(start_date);
        loan.setLoan_end_date(endDate);

        em.persist(loan);

        System.out.println("Loan created successfully");

    }
}
