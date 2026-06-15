import java.sql.*;
import java.util.Scanner;
public class LibrarySystem {
    private static final String URL = "jdbc:mysql://localhost:3306/LibraryDB";
    private static final String USER = "root";
    private static final String PASSWORD ="sruthi9505"; 
    public static void main(String[] args) {
        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
             Scanner scanner = new Scanner(System.in)) {
            System.out.println("--- Welcome to the Library Management System ---");
            while (true) {
                System.out.println("\n1. Add Book");
                System.out.println("2. View Books");
                System.out.println("3. Issue Book");
                System.out.println("4. Return Book");
                System.out.println("5. Exit");
                System.out.print("Enter your choice: ");
                int choice = scanner.nextInt();
                scanner.nextLine();
                switch (choice) {
                    case 1:
                        System.out.print("Enter Book Title: ");
                        String title = scanner.nextLine();
                        System.out.print("Enter Author Name: ");
                        String author = scanner.nextLine();
                        addBook(conn, title, author);
                        break;
                    case 2:
                        viewBooks(conn);
                        break;
                    case 3:
                        System.out.print("Enter Book ID to issue: ");
                        int issueId = scanner.nextInt();
                        issueBook(conn, issueId);
                        break;
                    case 4:
                        System.out.print("Enter Book ID to return: ");
                        int returnId = scanner.nextInt();
                        returnBook(conn, returnId);
                        break;
                    case 5:
                        System.out.println("Thank you for using the Library System!");
                        return;
                    default:
                        System.out.println("Invalid choice. Please try again.");
                }
            }
        } catch (SQLException e) {
            System.out.println("Database connection error: " + e.getMessage());
        }
    }
    private static void addBook(Connection conn, String title, String author) throws SQLException {
        String query = "INSERT INTO books (title, author) VALUES (?, ?)";
        try (PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setString(1, title);
            pstmt.setString(2, author);
            pstmt.executeUpdate();
            System.out.println("✔ Book successfully added!");
        }
    }
    private static void viewBooks(Connection conn) throws SQLException {
        String query = "SELECT * FROM books";
        try (Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {
            System.out.println("\n--- Book Inventory ---");
            System.out.printf("%-5s %-30s %-20s %-10s\n", "ID", "Title", "Author", "Status");
            while (rs.next()) {
                String status = rs.getBoolean("is_issued") ? "Issued" : "Available";
                System.out.printf("%-5d %-30s %-20s %-10s\n", 
                    rs.getInt("id"), rs.getString("title"), rs.getString("author"), status);
            }
        }
    }
    private static void issueBook(Connection conn, int id) throws SQLException {
        String query = "UPDATE books SET is_issued = TRUE WHERE id = ? AND is_issued = FALSE";
        try (PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setInt(1, id);
            int rowsAffected = pstmt.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println(" Book has been successfully issued!");
            } else {
                System.out.println(" Book is either already issued or ID does not exist.");
            }
        }
    }
    private static void returnBook(Connection conn, int id) throws SQLException {
        String query = "UPDATE books SET is_issued = FALSE WHERE id = ? AND is_issued = TRUE";
        try (PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setInt(1, id);
            int rowsAffected = pstmt.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println(" Book successfully returned!");
            } else {
                System.out.println(" This book wasn't marked as issued.");
            }
        }
    }
}