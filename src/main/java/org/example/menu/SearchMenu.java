package org.example.menu;

import jakarta.persistence.EntityManager;
import org.example.utils.JpaUtil;
import org.example.CRUD.*;
import java.util.Scanner;
import java.util.List;
import org.example.model.*;
import java.util.Collections;
import java.util.ArrayList;

public class SearchMenu {

    public static void searchDataMenu(Scanner input){

        EntityManager em = JpaUtil.getEntityManager();

        try{

            boolean iterate = true;
            while(iterate){

                System.out.println("1. Member Search | 2. Book Search | 3. Currently Loaned Books");
                System.out.println("4. Member Loan Count | 5. Overdue Books | 6. Members with Overdue Loans");
                System.out.println("0. Back to Main Menu");
                String option = input.nextLine();

                switch(option){
                    case "1":
                        System.out.println("Enter the name or surname of the Member to search");
                        String name = input.nextLine();
                        var members = Read.searchMembers(em, name);
                        System.out.println("Members that matched: " + name);
                        displayQuery(members);
                        break;
                    case "2":
                        System.out.println("Enter the title or the author of the Book to search");
                        String title = input.nextLine();
                        var books = Read.searchBooks(em, title);
                        System.out.println("Books that matched: " + title);
                        displayQuery(books);
                        break;
                    case "3":
                        var loanedBooks = Read.searchLoanedBooks(em);
                        System.out.println("List of all loaned books");
                        displayQuery(loanedBooks);
                        break;
                    case "4":
                        System.out.println("Enter the Id of the Member to see its loan count");
                        Integer memberId = input.nextInt();
                        input.nextLine();
                        Long loans = Read.searchMemberLoanCount(em, memberId);
                        System.out.println("The selected member has " + loans + " active loans");
                        break;
                    case "5":
                        var overdueLoans = Read.searchOverdueLoans(em);
                        System.out.println("List of all overdue Loans");
                        displayOverdueLoans(overdueLoans);
                        break;
                    case "6":
                        var overdueMembers = Read.searchOverdueMembers(em);
                        displayOverdueMembers(overdueMembers);
                        break;
                    case "0":
                        iterate = false;
                        break;
                    default:
                        System.out.println("Invalid option. Please try again");
                        break;
                }

            }

        }
        finally{
            if(em.isOpen()){
                em.close();
            }
        }

    }

    private static void displayQuery(List<?> query){

        if(query == null || query.isEmpty()){

            System.out.println("\nNo valid result");
            return;

        }

        System.out.println(" ");

        for(var elemento : query){
            System.out.println(elemento);
        }

    }

    private static void displayOverdueMembers(List<Member> members){

        if(members == null || members.isEmpty()){

            System.out.println("\nNo valid result");
            return;

        }

        System.out.println("List of all members with overdue Loans");

        for(Member member : members){

            System.out.println(member.printOverdue());

        }

    }

    private static void displayOverdueLoans(List<Loan> loans){

        if(loans == null || loans.isEmpty()){

            System.out.println("\nNo valid result");
            return;

        }

        System.out.println("List of all overdue Loans");

        for(Loan loan : loans){

            System.out.println("Loan ID: " + loan.getLoan_id() + " Loaned Book title: " + loan.getBook().getTitle() + " Loaned Member: " + loan.getMember().getFirst_name() + " Loan Start/End dates " + loan.getLoan_start_date() + "/" + loan.getLoan_end_date());

        }
    }
}
