package org.example;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Scanner;

public class MainMenu {

    private static final String URL = "jdbc:mariadb://localhost:13306/library_db";
    private static final String USER = "root";
    private static final String PASS = "root";


    Scanner input = new Scanner(System.in);

    public void menu(){

        System.out.println("Welcome to Library Management App\n");

        try(Connection conn = DriverManager.getConnection(URL, USER, PASS)) {

            boolean iterate = true;
            while (iterate) {

                System.out.println("Please select an option");
                System.out.println("1. Reset Database State | 2. Add Data | 3. Modify Data");
                System.out.println("4. Delete Data | 5. Execute Search & Analytical Queries");
                System.out.println("0. Exit Application");
                String option = input.nextLine();

                switch (option) {

                    case "1":
                        DBConnection.resetDB(input, conn);
                        break;
                    case "2":
                        addData(input, conn);
                        break;
                    case "3":
                        modifyData(input, conn);
                        break;
                    case "4":
                        deleteData(input, conn);
                        break;
                    case "5":
                        searchMenu(input, conn);
                        break;
                    case "0":
                        iterate = false;
                        System.out.println("Bye!");
                        break;

                }
            }
        }
        catch(SQLException e){
            System.err.println("MariaDB Connection Error: " + e.getMessage());
        }
        catch(Exception e){
            System.err.println("Unexpected Error: " + e.getMessage());
        }
    }

    private void addData(Scanner input, Connection conn){

        System.out.println("Choose the table to insert the data");
        System.out.println("1. Books | 2. Members | 3. Loans");
        String option = input.nextLine();

        switch(option){
            case "1":
                DBConnection.addBook(conn);
                break;
            case "2":
                DBConnection.addMember(conn);
                break;
            case "3":
                DBConnection.addLoan(conn);
                break;
            default:
                System.out.println("Invalid option. Returning to main menu");
        }

    }

    private void modifyData(Scanner input, Connection conn){

        System.out.println("Choose the table to modify the data");
        System.out.println("1. Books | 2. Members | 3. Loans");
        String option = input.nextLine();

        switch(option){
            case "1":
                DBConnection.modifyBook(conn);
                break;
            case "2":
                DBConnection.modifyMember(conn);
                break;
            case "3":
                DBConnection.modifyLoan(conn);
                break;
            default:
                System.out.println("Invalid option. Returning to main menu");
        }

    }

    private void deleteData(Scanner input, Connection conn){

        System.out.println("Choose the table to delete the data");
        System.out.println("1. Books | 2. Members | 3. Loans");
        String option = input.nextLine();

        switch(option){
            case "1":
                DBConnection.deleteBook(conn);
                break;
            case "2":
                DBConnection.deleteMember(conn);
                break;
            case "3":
                DBConnection.deleteLoan(conn);
                break;
            default:
                System.out.println("Invalid option. Returning to main menu");
        }

    }

    private void searchMenu(Scanner input, Connection conn){


        boolean iterate = true;
        while(iterate){

            System.out.println("Choose the Query you want to perform");
            System.out.println("1. Member Search | 2. Book Search | 3. Currently Loaned Books");
            System.out.println("4. Member Loan Count | 5. Overdue Books | 6. Members with overdue Loans");
            System.out.println("0. Exit to main Menu");
            String option = input.nextLine();

            switch(option){
                case "1":
                    DBConnection.memberSearch(conn);
                    break;
                case "2":
                    DBConnection.bookSearch(conn);
                    break;
                case "3":
                    DBConnection.loanedBooks(conn);
                    break;
                case "4":
                    DBConnection.memberLoanCount(conn);
                    break;
                case "5":
                    DBConnection.overdueBooks(conn);
                    break;
                case "6":
                    DBConnection.membersOverdue(conn);
                    break;
                case "0":
                    iterate = false;
                    System.out.println("Returning to main menu");
                    break;

            }
        }
    }
}
