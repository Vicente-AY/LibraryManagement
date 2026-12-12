package org.example.CRUD;

import jakarta.persistence.EntityManager;
import org.example.model.Book;
import org.example.model.Loan;
import org.example.model.Member;

import java.util.List;

public class Read {

    public static List<Member> searchMembers(EntityManager em, String name){

        return em.createQuery(
            "SELECT m FROM Member m WHERE LOWER(m.first_name) LIKE LOWER(:name) OR LOWER(m.last_name) LIKE LOWER(:name)", Member.class
        ).setParameter("name", "%" + name + "%").getResultList();


    }

    public static List<Book> searchBooks(EntityManager em, String name){

        return em.createQuery(
            "SELECT b FROM Book b WHERE LOWER(b.title) LIKE LOWER(:name) OR LOWER(b.author) LIKE LOWER(:name)", Book.class
        ).setParameter("name", "%" + name + "%").getResultList();

    }

    public static List<Book> searchLoanedBooks(EntityManager em){

        return em.createQuery(
            "SELECT DISTINCT l.book FROM Loan l WHERE l.end_date >= CURRENT_DATE", Book.class
        ).getResultList();

    }

    public static Integer searchMemberLoanCount(EntityManager em, Integer member_id){

        return em.createQuery(
            "SELECT COUNT(l) FROM Loan l WHERE l.member_id = :member_id AND l.end_date >= CURRENT_DATE", Member.class
        ).setParameter("member_id", member_id).getResultList().size();

    }

    public static List<Loan> searchOverdueBooks(EntityManager em){

        return em.createQuery(
            "SELECT l FROM Loan l JOIN FETCH l.book JOIN FETCH l.member WHERE l.endDate < CURRENT_DATE", Loan.class
        ).getResultList();

    }

    public static List<Member> searchOverdueMembers(EntityManager em){

        return em.createQuery(
            "SELECT DISTINCT l.member FROM Loan l WHERE l.end_date < CURRENT_DATE", Member.class
        ).getResultList();

    }
}
