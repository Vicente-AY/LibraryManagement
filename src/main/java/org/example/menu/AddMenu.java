package org.example.menu;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import org.example.utils.JpaUtil;
import org.example.CRUD.*;

import java.util.Scanner;

public class AddMenu {

    public static void addDataMenu(Scanner input){

        EntityManager em = JpaUtil.getEntityManager();
        EntityTransaction tx = em.getTransaction();

        int count = 0;
        try{

            tx.begin();

            boolean iterate = true;
            while(iterate){

                System.out.println("\nWhat type of data do you want to add?");
                System.out.println("1. Books | 2. Members | 3. Loans");
                System.out.println("0. Back to Main Menu");
                String option = input.nextLine();

                switch(option){
                    case "1":
                        Create.addBook(em, input);
                        count++;
                        break;
                    case "2":
                        Create.addMember(em, input);
                        count++;
                        break;
                    case "3":
                        Create.addLoan(em, input);
                        count++;
                        break;
                    case "0":
                        iterate = false;
                        break;
                    default:
                        System.out.println("Invalid option. Please try again");
                        break;
                }

                if(count > 0){

                    System.out.println("Continue Adding Data? (Y/N)");
                    String keepAdding = input.nextLine();

                    if(!keepAdding.trim().equalsIgnoreCase("y")){
                        iterate = false;
                    }

                }

            }

            if(count > 0 && tx.isActive()){

                System.out.println("Do you want to COMMIT the changes? (Y/N)");
                String save = input.nextLine();
                if(save.trim().equalsIgnoreCase("y")){

                    tx.commit();
                    System.out.println("Changes commited");

                }
                else{

                    tx.rollback();
                    System.out.println("Changes rolled back");

                }

            }
            else if(tx.isActive()){
                tx.rollback();
            }

        }
        catch(Exception e){
            if(tx.isActive()){
                tx.rollback();
            }
            System.out.println("Transaction error. Executing automatic rollback " + e.getMessage());
        }
        finally{
            if(em.isOpen()){
                em.close();
            }
        }
    }
}
