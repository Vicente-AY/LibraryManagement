package org.example.menu;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import org.example.CRUD.Delete;
import org.example.utils.JpaUtil;

import java.util.Scanner;

public class HibernateMenu {

    public static void menuHibernate(){

        Scanner input = new Scanner(System.in);

        System.out.println("Welcome to Library Management App");

        JpaUtil.getEntityManagerFactory();

        boolean iterate = true;

        try{
            while(iterate){

                System.out.println("1. Add Data | 2. Modify Data");
                System.out.println("3. Delete Data | 4. Search and Analytical Queries");
                System.out.println("0. Exit Application");
                String option = input.nextLine();

                switch(option){

                    case "1":
                        AddMenu.addDataMenu(input);
                        break;
                    case "2":
                        ModifyMenu.modifyDataMenu(input);
                        break;
                    case "3":
                        DeleteMenu.deleteDataMenu(input);
                        break;
                    case "4":
                        SearchMenu.searchDataMenu(input);
                        break;
                    case "0":
                        System.out.println("Bye!");
                        iterate = false;
                        break;
                    default:
                        System.out.println("Invalid option. Please try again");
                        break;

                }

            }
        }
        finally{
            JpaUtil.close();
        }

    }

}
