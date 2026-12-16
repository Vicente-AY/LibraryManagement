package org.example.CRUD;

import jakarta.persistence.EntityManager;
import org.example.model.Book;
import org.example.model.Loan;
import org.example.model.Member;

import java.time.LocalDate;
import java.util.Scanner;

public class Delete {

    public static void deleteMember(EntityManager em, Scanner input){

        System.out.println("Enter the Member's ID to delete");
        Integer member_id = Integer.parseInt(input.nextLine());

        Member member = em.find(Member.class, member_id);
        if(member == null){
            System.out.println("Member not found");
            return;
        }

        Long loans = em.createQuery(
                "SELECT COUNT(l) FROM Loan l WHERE l.member.member_num = :member_id", Long.class
        ).setParameter("member_id", member_id).getSingleResult();

        if(loans > 0){
            System.out.println("Member " + member.getFirst_name() + " has " + loans + " active loans and cannot be deleted");
            return;
        }

        em.remove(member);

        System.out.println("Member deleted successfully");

    }

    public static void deleteBook(EntityManager em, Scanner input){

        System.out.println("Enter the Book's ID to delete");
        Integer book_id = Integer.parseInt(input.nextLine());

        Book book = em.find(Book.class, book_id);
        if(book == null){
            System.out.println("Book not found");
            return;
        }

        Long loans = em.createQuery(
            "SELECT COUNT(l) FROM Loan l WHERE l.book_id = :bookId", Long.class
        ).setParameter("book_id", book_id).getSingleResult();

        if(loans > 0){
            System.out.println("Book " + book.getTitle() + " has " + loans + " active loans and cannot be deleted");
            return;
        }

        em.remove(book);

        System.out.println("Member deleted successfully");

    }

    public static void deleteLoan(EntityManager em, Scanner input){

        System.out.println("Enter the Loan's ID to delete");
        Integer loan_id = Integer.parseInt(input.nextLine());

        Loan loan = em.find(Loan.class, loan_id);
        if(loan == null){
            System.out.println("Loan not found");
            return;
        }

        if(loan.getLoan_end_date().isAfter(LocalDate.now())){
            System.out.println("The loan still active and cannot be removed");
            return;
        }

        em.remove(loan);

        System.out.println("Loan deleted successfully");

    }
}
