package org.example.CRUD;

import jakarta.persistence.EntityManager;
import org.example.model.Book;
import org.example.model.Loan;
import org.example.model.Member;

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

        Integer loans = em.createQuery(
                "SELECT COUNT(loan) FROM loans l WHERE l.member_id = :member_id", Integer.class)
                .setParameter("member_id", member_id).getSingleResult();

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

        Integer loans = em.createQuery(
                        "SELECT COUNT(loan) FROM loans l WHERE l.book_id = :bookId", Integer.class)
                .setParameter("book_id", book_id).getSingleResult();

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
            System.out.println("Member not found");
            return;
        }

        em.remove(loan);

        System.out.println("Member deleted successfully");

    }
}
