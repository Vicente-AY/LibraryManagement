package org.example.menu;

import java.sql.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class DBConnection {

    public static boolean idExists(String table, int id, Connection conn){

        String sql = "";

        switch (table) {
            case "books" -> sql = "SELECT book_id FROM books WHERE book_id = ?";
            case "members" -> sql = "SELECT member_num FROM members WHERE member_num = ?";
            case "loans" -> sql = "SELECT loan_id FROM loans WHERE loan_id = ?";

            default -> {
                System.err.println("Tabla no permitida o no válida: " + table);
                return false;
            }
        }

        try(PreparedStatement pstmt = conn.prepareStatement(sql)){

            pstmt.setInt(1, id);

            ResultSet result = pstmt.executeQuery();

            if(result.next()){
                return true;
            }
        }
        catch(SQLException e){
            System.err.println("MariaDB Connection Error: " + e.getMessage());
        }
        catch(Exception e){
            System.err.println("Unexpected Error: " + e.getMessage());
        }

        return false;
    }

    public static void resetDB(Scanner input, Connection conn){

        String sql = "{call ResetLibraryDB()";
        String sentence = "Reset Library Database";

        System.out.println("You are about to Reset the Library Database removing all its records. Type the next sentence to continue");
        System.out.println(sentence);
        String userInput = input.nextLine();

        if(!userInput.equals(sentence)){
            System.out.println("Cancelling Reset Operation");
            return;
        }
        else{
            System.out.println("Resetting Library DB");
        }

        try(CallableStatement cstmt = conn.prepareCall(sql)){

            cstmt.execute();

            System.out.println("ResetLibraryDB procedure executed successfully");
            System.out.println("The Database has been filled with sample records");

        }
        catch(SQLException e){
            System.err.println("MariaDB Connection Error: " + e.getMessage());
        }
        catch(Exception e){
            System.err.println("Unexpected Error: " + e.getMessage());
        }

    }

    public static void addBook(Connection conn){

        Scanner input = new Scanner(System.in);

        int count = 0;
        String sql = "INSERT INTO books (title, num_copies, author, num_pages) VALUES(?, ?, ?, ?)";
        boolean originalAutocommit = false;

        try(PreparedStatement pstmt = conn.prepareStatement(sql)) {

            originalAutocommit = conn.getAutoCommit();
            conn.setAutoCommit(false);

            boolean iterate = true;
            while(iterate) {

                System.out.println("Enter the Book Title");
                String title = input.nextLine();

                System.out.println("Enter the number of available copies");
                int nCopies = input.nextInt();
                input.nextLine();

                System.out.println("Enter the Book Author");
                String author = input.nextLine();

                System.out.println("Enter the Number of pages of the Book");
                int npages = input.nextInt();
                input.nextLine();

                pstmt.setString(1, title);
                pstmt.setInt(2, nCopies);
                pstmt.setString(3, author);
                pstmt.setInt(4, npages);

                pstmt.execute();
                count++;
                System.out.println("Book Added Successfully!");

                System.out.println("Add another Book? (Y/N)");
                String answer = input.nextLine();
                if(answer.equalsIgnoreCase("n")){
                    iterate = false;
                }

            }

            if(count > 0){

                System.out.println("Do you want to save the changes? (Y/N)");
                String answer = input.nextLine();

                if(answer.equalsIgnoreCase("y")){
                    conn.commit();
                    System.out.println("Saved Successfully!");
                }
                else{
                    conn.rollback();
                    System.out.println("Transaction cancelled");
                }

            }

        }
        catch(SQLException e){
            System.err.println(e.getMessage());
            try{
                conn.rollback();
                System.out.println("Automatic Rollback");
            }
            catch(SQLException e1){
                System.err.println(e1.getMessage());
            }
        }
        finally{
            try {
                conn.setAutoCommit(originalAutocommit);
            }
            catch(SQLException e){
                System.err.println(e.getMessage());
            }
        }

    }

    public static void addMember(Connection conn){

        Scanner input = new Scanner(System.in);

        int count = 0;
        String sql = "INSERT INTO members (first_name, last_name, birth_date, phone) VALUES(?, ?, ?, ?)";
        boolean originalAutocommit = false;

        try(PreparedStatement pstmt = conn.prepareStatement(sql)) {

            originalAutocommit = conn.getAutoCommit();
            conn.setAutoCommit(false);

            boolean iterate = true;
            while(iterate) {

                System.out.println("Enter the Member's Name");
                String name = input.nextLine();

                System.out.println("Enter the Member's Surname");
                String surname = input.nextLine();

                System.out.println("Enter the Member's Birthdate");
                String bDateString = input.nextLine();

                DateTimeFormatter format = DateTimeFormatter.ofPattern("dd/MM/yyyy");

                LocalDate bDate = LocalDate.parse(bDateString, format);

                System.out.println("Enter the Member's phone number");
                String phoneNumber = input.nextLine();

                pstmt.setString(1, name);
                pstmt.setString(2, surname);
                pstmt.setDate(3, Date.valueOf(bDate));
                pstmt.setString(4, phoneNumber);

                pstmt.execute();
                count++;
                System.out.println("Member Added Successfully!");

                System.out.println("Add another Member? (Y/N)");
                String answer = input.nextLine();
                if(answer.equalsIgnoreCase("n")){
                    iterate = false;
                }

            }

            if(count > 0){

                System.out.println("Do you want to save the changes? (Y/N)");
                String answer = input.nextLine();

                if(answer.equalsIgnoreCase("y")){
                    conn.commit();
                    System.out.println("Saved Successfully!");
                }
                else{
                    conn.rollback();
                    System.out.println("Transaction cancelled");
                }

            }

        }
        catch(SQLException e){
            System.err.println(e.getMessage());
            try{
                conn.rollback();
                System.out.println("Automatic Rollback");
            }
            catch(SQLException e1){
                System.err.println(e1.getMessage());
            }
        }
        finally{
            try {
                conn.setAutoCommit(originalAutocommit);
            }
            catch(SQLException e){
                System.err.println(e.getMessage());
            }
        }

    }

    public static void addLoan(Connection conn){

        Scanner input = new Scanner(System.in);

        int count = 0;
        String sql = "INSERT INTO loans (book_id, member_num, loan_start_date, loan_end_date) VALUES(?, ?, ?, ?)";
        boolean originalAutocommit = false;

        try(PreparedStatement pstmt = conn.prepareStatement(sql)) {

            originalAutocommit = conn.getAutoCommit();
            conn.setAutoCommit(false);

            boolean iterate = true;
            while(iterate) {

                System.out.println("Enter the Id of the loaned Book");
                int bookId = input.nextInt();
                input.nextLine();

                boolean bookExists = idExists("books", bookId, conn);

                if(!bookExists){
                    System.err.println("Book does not exist!");
                    return;
                }

                System.out.println("Enter the Id of the Member who takes out the loan");
                int memberId = input.nextInt();
                input.nextLine();

                boolean memberExists = idExists("members", memberId, conn);

                if(!memberExists){
                    System.err.println("Member does not exist!");
                    return;
                }

                DateTimeFormatter format = DateTimeFormatter.ofPattern("dd/MM/yyyy");

                System.out.println("Enter the start Date of the loan (dd/MM/yyyy)");
                String startDateString = input.nextLine();
                LocalDate startDate = LocalDate.parse(startDateString, format);

                System.out.println("Enter the end Date of the loan (dd/MM/yyyy)");
                String endDateString = input.nextLine();
                LocalDate endDate = LocalDate.parse(endDateString, format);

                pstmt.setInt(1, bookId);
                pstmt.setInt(2, memberId);
                pstmt.setDate(3, Date.valueOf(startDate));
                pstmt.setDate(4, Date.valueOf(endDate));

                pstmt.execute();
                count++;
                System.out.println("Loan Added Successfully!");

                System.out.println("Add another Loan? (Y/N)");
                String answer = input.nextLine();
                if(answer.equalsIgnoreCase("n")){
                    iterate = false;
                }

            }

            if(count > 0){

                System.out.println("Do you want to save the changes? (Y/N)");
                String answer = input.nextLine();

                if(answer.equalsIgnoreCase("y")){
                    conn.commit();
                    System.out.println("Saved Successfully!");
                }
                else{
                    conn.rollback();
                    System.out.println("Transaction cancelled");
                }

            }

        }
        catch(SQLException e){
            System.err.println(e.getMessage());
            try{
                conn.rollback();
                System.out.println("Automatic Rollback");
            }
            catch(SQLException e1){
                System.err.println(e1.getMessage());
            }
        }
        finally{
            try {
                conn.setAutoCommit(originalAutocommit);
            }
            catch(SQLException e){
                System.err.println(e.getMessage());
            }
        }

    }

    public static void modifyBook(Connection conn){

        Scanner input = new Scanner(System.in);

        boolean originalAutocommit = false;
        int count = 0;
        String sql = "UPDATE books SET title = ?, num_copies = ?, author = ?, num_pages = ? WHERE book_id = ?";

        try(PreparedStatement pstmt = conn.prepareStatement(sql)) {

            originalAutocommit =  conn.getAutoCommit();
            conn.setAutoCommit(false);

            boolean iterate = true;
            while(iterate) {

                System.out.println("Enter the Id of the Book to modify");
                int bookId = input.nextInt();
                input.nextLine();

                boolean bookExists = idExists("books", bookId, conn);

                if (!bookExists) {
                    System.err.println("\nThe Id introduced doesnt exists. Or Cannot connect with Database");
                    return;
                }

                System.out.println("Enter the new Title of the Book");
                String title = input.nextLine();

                System.out.println("Enter the number of copies Available for the Book");
                int copies = input.nextInt();
                input.nextLine();

                System.out.println("Enter the Author of the Book");
                String author = input.nextLine();

                System.out.println("Enter the number of pages of the Book");
                int pages = input.nextInt();
                input.nextLine();

                pstmt.setString(1, title);
                pstmt.setInt(2, copies);
                pstmt.setString(3, author);
                pstmt.setInt(4, pages);
                pstmt.setInt(5, bookId);

                pstmt.execute();
                count++;
                System.out.println("Book Updated Successfully! ");

                System.out.println("Do you want to update another Book? (Y/N)");
                String answer = input.nextLine();
                if(answer.equalsIgnoreCase("n")){
                    iterate = false;
                }
            }

            if(count > 0){
                System.out.println("Do you want to save the changes? (Y/N)");
                String answer = input.nextLine();
                if(answer.equalsIgnoreCase("y")){
                    conn.commit();
                    System.out.println("Saved Successfully!");
                }
                else{
                    conn.rollback();
                    System.out.println("Transaction cancelled");
                }
            }

        }
        catch(SQLException e){
            System.err.println(e.getMessage());
            try{
                conn.rollback();
                System.out.println("Automatic Rollback");
            }
            catch(SQLException e1){
                System.err.println(e1.getMessage());
            }
        }
        finally{
            try{
                conn.setAutoCommit(originalAutocommit);
            }
            catch(SQLException e){
                System.err.println(e.getMessage());
            }
        }
    }

    public static void modifyMember(Connection conn){

        Scanner input = new Scanner(System.in);

        boolean originalAutocommit = false;
        int count = 0;
        String sql = "UPDATE members SET first_name = ?, last_name = ?, birth_date = ?, phone = ? WHERE member_num = ?";

        try(PreparedStatement pstmt = conn.prepareStatement(sql)) {

            originalAutocommit =  conn.getAutoCommit();
            conn.setAutoCommit(false);

            boolean iterate = true;
            while(iterate) {

                System.out.println("Enter the Id of the Member to modify");
                int memberId = input.nextInt();
                input.nextLine();

                boolean memberExists = idExists("members", memberId, conn);

                if (!memberExists) {
                    System.err.println("\nThe Id introduced doesnt exists. Or Cannot connect with Database");
                    return;
                }

                System.out.println("Enter the new Name for the Member");
                String fName = input.nextLine();

                System.out.println("Enter the new Surname for the Member");
                String surname = input.nextLine();

                DateTimeFormatter format = DateTimeFormatter.ofPattern("dd/MM/yyyy");
                System.out.println("Enter the new Birth Date of the Member (dd/MM/yyyy)");
                String bDateString = input.nextLine();
                LocalDate bDate = LocalDate.parse(bDateString, format);

                System.out.println("Enter the number phone of the Member");
                String phone = input.nextLine();

                pstmt.setString(1, fName);
                pstmt.setString(2, surname);
                pstmt.setDate(3, Date.valueOf(bDate));
                pstmt.setString(4, phone);
                pstmt.setInt(5, memberId);

                pstmt.execute();
                count++;
                System.out.println("Member Updated Successfully! ");

                System.out.println("Do you want to update another Member? (Y/N)");
                String answer = input.nextLine();
                if(answer.equalsIgnoreCase("n")){
                    iterate = false;
                }
            }

            if(count > 0){
                System.out.println("Do you want to save the changes? (Y/N)");
                String answer = input.nextLine();
                if(answer.equalsIgnoreCase("y")){
                    conn.commit();
                    System.out.println("Saved Successfully!");
                }
                else{
                    conn.rollback();
                    System.out.println("Transaction cancelled");
                }
            }

        }
        catch(SQLException e){
            System.err.println(e.getMessage());
            try{
                conn.rollback();
                System.out.println("Automatic Rollback");
            }
            catch(SQLException e1){
                System.err.println(e1.getMessage());
            }
        }
        finally{
            try{
                conn.setAutoCommit(originalAutocommit);
            }
            catch(SQLException e){
                System.err.println(e.getMessage());
            }
        }
    }

    public static void modifyLoan(Connection conn){

        Scanner input = new Scanner(System.in);

        boolean originalAutocommit = false;
        int count = 0;
        String sql = "UPDATE loans SET book_id = ?, member_num = ?, loan_start_date = ?, loan_end_date = ? WHERE loan_id = ?";

        try(PreparedStatement pstmt = conn.prepareStatement(sql)) {

            originalAutocommit =  conn.getAutoCommit();
            conn.setAutoCommit(false);

            boolean iterate = true;
            while(iterate) {

                System.out.println("Enter the Id of the Loan to modify");
                int loanId = input.nextInt();
                input.nextLine();

                boolean loanExists = idExists("loans", loanId, conn);

                if (!loanExists) {
                    System.err.println("\nThe Id introduced doesnt exists. Or Cannot connect with Database");
                    return;
                }

                System.out.println("Enter the new Book for the Loan");
                int bookId = input.nextInt();
                input.nextLine();

                boolean bookExists = idExists("books", bookId, conn);

                if (!bookExists) {
                    System.err.println("\nThe Id introduced doesnt exists. Or Cannot connect with Database");
                    return;
                }

                System.out.println("Enter the new Member for the Loan");
                int memberId = input.nextInt();
                input.nextLine();

                boolean memberExists = idExists("members", memberId, conn);

                if (!memberExists) {
                    System.err.println("\nThe Id introduced doesnt exists. Or Cannot connect with Database");
                    return;
                }

                DateTimeFormatter format = DateTimeFormatter.ofPattern("dd/MM/yyyy");
                System.out.println("Enter the new Start Date of the Loan (dd/MM/yyyy)");
                String startDateString = input.nextLine();
                LocalDate startDate = LocalDate.parse(startDateString, format);

                System.out.println("Enter the new End Date of the Loan (dd/MM/yyyy)");
                String endDateString = input.nextLine();
                LocalDate endDate = LocalDate.parse(endDateString, format);

                pstmt.setInt(1, bookId);
                pstmt.setInt(2, memberId);
                pstmt.setDate(3, Date.valueOf(startDate));
                pstmt.setDate(4, Date.valueOf(endDate));
                pstmt.setInt(5, loanId);

                pstmt.execute();
                count++;
                System.out.println("Loan Updated Successfully! ");

                System.out.println("Do you want to update another Loan? (Y/N)");
                String answer = input.nextLine();
                if(answer.equalsIgnoreCase("n")){
                    iterate = false;
                }
            }

            if(count > 0){
                System.out.println("Do you want to save the changes? (Y/N)");
                String answer = input.nextLine();
                if(answer.equalsIgnoreCase("y")){
                    conn.commit();
                    System.out.println("Saved Successfully!");
                }
                else{
                    conn.rollback();
                    System.out.println("Transaction cancelled");
                }
            }

        }
        catch(SQLException e){
            System.err.println(e.getMessage());
            try{
                conn.rollback();
                System.out.println("Automatic Rollback");
            }
            catch(SQLException e1){
                System.err.println(e1.getMessage());
            }
        }
        finally{
            try{
                conn.setAutoCommit(originalAutocommit);
            }
            catch(SQLException e){
                System.err.println(e.getMessage());
            }
        }
    }

    public static void deleteBook(Connection conn){

        Scanner input = new Scanner(System.in);

        boolean originalAutoCommit = false;
        int count = 0;
        String sql = "DELETE FROM books WHERE book_id = ?";

        try(PreparedStatement pstmt = conn.prepareStatement(sql)) {

            originalAutoCommit = conn.getAutoCommit();
            conn.setAutoCommit(false);

            boolean iterate = true;
            while(iterate) {

                System.out.println("Enter the Id of the book to delete");
                int bookId = input.nextInt();
                input.nextLine();

                boolean bookExists = idExists("books", bookId, conn);

                if (!bookExists) {
                    System.err.println("\nThe ID introduced doesnt exists. Or Cannot connect with Database");
                    return;
                }

                try(PreparedStatement pstmt2 = conn.prepareStatement("SELECT * FROM loans WHERE book_id = ?")) {
                    pstmt2.setInt(1, bookId);
                    ResultSet rs = pstmt2.executeQuery();
                    if(rs.next()){
                        System.out.println("The Book has active loans. Cannot be deleted");
                        return;
                    }
                }

                pstmt.setInt(1, bookId);

                pstmt.execute();
                count++;
                System.out.println("Book Deleted Successfully!");

                System.out.println("Do you want to delete another Book? (Y/N)");
                String answer = input.nextLine();
                if(answer.equalsIgnoreCase("n")){
                    iterate = false;
                }
            }

            if(count > 0){
                System.out.println("Do you want to save the changes? (Y/N)");
                String answer = input.nextLine();
                if(answer.equalsIgnoreCase("y")){
                    conn.commit();
                    System.out.println("Saved Successfully!");
                }
                else{
                    conn.rollback();
                    System.out.println("Transaction cancelled");
                }
            }

        }
        catch(SQLException e){
            System.err.println(e.getMessage());
            try{
                conn.rollback();
                System.out.println("Automatic Rollback");
            }
            catch(SQLException e1){
                System.err.println(e1.getMessage());
            }
        }
        finally{
            try{
                conn.setAutoCommit(originalAutoCommit);
            }
            catch(SQLException e){
                System.err.println(e.getMessage());
            }
        }

    }

    public static void deleteMember(Connection conn){

        Scanner input = new Scanner(System.in);

        boolean originalAutoCommit = false;
        int count = 0;
        String sql = "DELETE FROM members WHERE member_num = ?";

        try(PreparedStatement pstmt = conn.prepareStatement(sql)) {

            originalAutoCommit = conn.getAutoCommit();
            conn.setAutoCommit(false);

            boolean iterate = true;
            while(iterate) {

                System.out.println("Enter the Id of the Member to delete");
                int memberId = input.nextInt();
                input.nextLine();

                boolean memberExists = idExists("members", memberId, conn);

                if (!memberExists) {
                    System.err.println("\nThe ID introduced doesnt exists. Or Cannot connect with Database");
                    return;
                }

                pstmt.setInt(1, memberId);

                try(PreparedStatement pstmt2 = conn.prepareStatement("SELECT * FROM loans WHERE member_num = ?")) {
                    pstmt2.setInt(1, memberId);
                    ResultSet rs = pstmt2.executeQuery();
                    if(rs.next()){
                        System.out.println("The Member has active loans. Cannot be deleted");
                        return;
                    }
                }

                pstmt.execute();
                count++;
                System.out.println("Member Deleted Successfully!");

                System.out.println("Do you want to delete another Member? (Y/N)");
                String answer = input.nextLine();
                if(answer.equalsIgnoreCase("n")){
                    iterate = false;
                }
            }

            if(count > 0){
                System.out.println("Do you want to save the changes? (Y/N)");
                String answer = input.nextLine();
                if(answer.equalsIgnoreCase("y")){
                    conn.commit();
                    System.out.println("Saved Successfully!");
                }
                else{
                    conn.rollback();
                    System.out.println("Transaction cancelled");
                }
            }

        }
        catch(SQLException e){
            System.err.println(e.getMessage());
            try{
                conn.rollback();
                System.out.println("Automatic Rollback");
            }
            catch(SQLException e1){
                System.err.println(e1.getMessage());
            }
        }
        finally{
            try{
                conn.setAutoCommit(originalAutoCommit);
            }
            catch(SQLException e){
                System.err.println(e.getMessage());
            }
        }

    }

    public static void deleteLoan(Connection conn){

        Scanner input = new Scanner(System.in);

        boolean originalAutoCommit = false;
        int count = 0;
        String sql = "DELETE FROM loans WHERE loan_id = ?";

        try(PreparedStatement pstmt = conn.prepareStatement(sql)) {

            originalAutoCommit = conn.getAutoCommit();
            conn.setAutoCommit(false);

            boolean iterate = true;
            while(iterate) {

                System.out.println("Enter the Id of the Loan to delete");
                int loanId = input.nextInt();
                input.nextLine();

                boolean loanExists = idExists("loans", loanId, conn);

                if (!loanExists) {
                    System.err.println("\nThe ID introduced doesnt exists. Or Cannot connect with Database");
                    return;
                }

                pstmt.setInt(1, loanId);

                pstmt.execute();
                count++;
                System.out.println("Loan Deleted Successfully!");

                System.out.println("Do you want to delete another Loan? (Y/N)");
                String answer = input.nextLine();
                if(answer.equalsIgnoreCase("n")){
                    iterate = false;
                }
            }

            if(count > 0){
                System.out.println("Do you want to save the changes? (Y/N)");
                String answer = input.nextLine();
                if(answer.equalsIgnoreCase("y")){
                    conn.commit();
                    System.out.println("Saved Successfully!");
                }
                else{
                    conn.rollback();
                    System.out.println("Transaction cancelled");
                }
            }

        }
        catch(SQLException e){
            System.err.println(e.getMessage());
            try{
                conn.rollback();
                System.out.println("Automatic Rollback");
            }
            catch(SQLException e1){
                System.err.println(e1.getMessage());
            }
        }
        finally{
            try{
                conn.setAutoCommit(originalAutoCommit);
            }
            catch(SQLException e){
                System.err.println(e.getMessage());
            }
        }

    }

    public static void bookSearch(Connection conn){

        Scanner input = new Scanner(System.in);

        System.out.println("Enter Books Title");
        String title = input.nextLine();

        String sql = "SELECT * FROM books WHERE title LIKE ? ";
        try(PreparedStatement pstmt = conn.prepareStatement(sql)){

            pstmt.setString(1, "%" + title + "%");

            ResultSet rs = pstmt.executeQuery();
            boolean found = false;
            while(rs.next()){

                if(!found){
                    System.out.printf("%-7s %-120s %-12s %-80s %-11s\n", "BOOK ID", "TITLE", "Nº OF COPIES", "AUTHOR", "Nº OF PAGES");
                    found = true;
                }

                System.out.printf("%-7s %-120s %-12s %-80s %-11s\n",
                        rs.getInt("book_id"),
                        rs.getString("title"),
                        rs.getInt("num_copies"),
                        rs.getString("author"),
                        rs.getInt("num_pages"));


            }

        }
        catch(SQLException e){
            System.err.println(e.getMessage());
        }

    }

    public static void memberSearch(Connection conn){

        Scanner input = new Scanner(System.in);

        System.out.println("Enter Member Name");
        String name = input.nextLine();

        String sql = "SELECT * FROM members WHERE first_name LIKE ? ";
        try(PreparedStatement pstmt = conn.prepareStatement(sql)){

            pstmt.setString(1, "%" + name + "%");

            ResultSet rs = pstmt.executeQuery();

            boolean found = false;
            while(rs.next()){

                if(!found){
                    System.out.printf("%-10s %-50s %-50s %-10s %-9s\n", "MEMBER ID", "FIRST NAME", "LAST NAME", "BIRTH DATE", "PHONE");
                    found = true;
                }

                System.out.printf("%-10s %-50s %-50s %-10s %-9s\n",
                        rs.getInt("member_num"),
                        rs.getString("first_name"),
                        rs.getString("last_name"),
                        rs.getDate("birth_date"),
                        rs.getString("phone"));


            }
            if(!found){
                System.out.println("No members found with that name");
            }

        }
        catch(SQLException e){
            System.err.println(e.getMessage());
        }

    }

    public static void loanedBooks(Connection conn){

        String sql = "SELECT b.title FROM books b JOIN loans l ON b.book_id = l.book_id WHERE l.loan_end_date >= CURRENT_DATE";
        try(PreparedStatement pstmt = conn.prepareStatement(sql)){

            ResultSet rs = pstmt.executeQuery();
            System.out.printf("%-120s\n", "BOOKS LOANED:");

            while(rs.next()){

                System.out.printf("%-120s\n",
                        rs.getString("title"));

            }

        }
        catch(SQLException e){
            System.err.println(e.getMessage());
        }

    }

    public static void memberLoanCount(Connection conn){

        Scanner input = new Scanner(System.in);

        System.out.println("Enter the Id of the Member");
        String memberIdString = input.nextLine();
        int memberId =  Integer.parseInt(memberIdString);
        boolean memberExists = idExists("members", memberId, conn);

        if(!memberExists){
            System.out.println("The ID introduced doesnt exists.");
            return;
        }

        String sql = "SELECT COUNT(m.member_num) AS total FROM members m JOIN loans l ON m.member_num = l.member_num WHERE m.member_num = ?";
        try(PreparedStatement pstmt = conn.prepareStatement(sql)){

            pstmt.setInt(1, memberId);

            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                int total = rs.getInt("total");
                System.out.println("The Member with Id: " + memberId + " Has " + total + " Books loaned");
            }

        }
        catch(SQLException e){
            System.err.println(e.getMessage());
        }

    }

    public static void overdueBooks(Connection conn){

        String sql = "SELECT COUNT (b.book_id) AS total FROM books b JOIN loans l ON b.book_id = l.book_id WHERE loan_end_date < CURRENT_DATE";
        try(PreparedStatement pstmt = conn.prepareStatement(sql)){

            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                int total = rs.getInt("total");
                System.out.println("There are: " + total + " Books with exceeded return deadline");
            }

        }
        catch(SQLException e){
            System.err.println(e.getMessage());
        }

    }

    public static void membersOverdue(Connection conn){

        String sql = "SELECT COUNT (m.member_num) AS total FROM members m JOIN loans l ON m.member_num = l.member_num WHERE loan_end_date < CURRENT_DATE";
        try(PreparedStatement pstmt = conn.prepareStatement(sql)){

            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                int total = rs.getInt("total");
                System.out.println("There are: " + total + " Members with exceeded return deadline");
            }

        }
        catch(SQLException e){
            System.err.println(e.getMessage());
        }

    }
}
