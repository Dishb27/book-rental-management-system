package dao;

import db.DBConnection;
import model.Borrow;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BorrowDAO {
    private Connection connection;

    public BorrowDAO() {
        this.connection = DBConnection.getInstance().getConnection();
    }

    // Get all borrowed books for a specific user with book title
    public List<Borrow> getBorrowedBooksByUserId(int userId) {
        List<Borrow> borrows = new ArrayList<>();
        String query = "SELECT br.borrow_id, br.book_id, b.title, br.borrow_date, br.due_date " + // Include borrow_id
                "FROM borrow_records br " +
                "JOIN books b ON br.book_id = b.book_id " +
                "WHERE br.user_id = ?";
        try (PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setInt(1, userId);
            ResultSet resultSet = statement.executeQuery();

            while (resultSet.next()) {
                Borrow borrow = new Borrow(
                        resultSet.getInt("borrow_id"), // Add borrow_id
                        resultSet.getInt("book_id"),
                        userId, // Pass userId explicitly
                        resultSet.getString("title"),
                        resultSet.getDate("borrow_date"),
                        resultSet.getDate("due_date")
                );
                borrows.add(borrow);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return borrows;
    }

    public boolean insertBorrowRecord(Borrow borrow) {
        String query = "INSERT INTO borrow_records (user_id, book_id, borrow_date, due_date) VALUES (?, ?, ?, ?)";

        System.out.println("Executing query: " + query);
        System.out.println("Parameters: userId=" + borrow.getUserId() + ", bookId=" + borrow.getBookId() +
                ", borrowDate=" + borrow.getBorrowedDate() + ", dueDate=" + borrow.getDueDate());

        try (PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setInt(1, borrow.getUserId());
            statement.setInt(2, borrow.getBookId());
            statement.setDate(3, borrow.getBorrowedDate());
            statement.setDate(4, borrow.getDueDate());

            int rowsInserted = statement.executeUpdate();
            return rowsInserted > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}