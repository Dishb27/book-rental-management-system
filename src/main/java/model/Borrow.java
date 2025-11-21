package model;

import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.StringProperty;
import javafx.beans.property.SimpleStringProperty;
import java.sql.Date;

public class Borrow {
    private IntegerProperty borrowId;
    private IntegerProperty bookId;
    private IntegerProperty userId;
    private StringProperty bookTitle;
    private ObjectProperty<Date> borrowedDate;
    private ObjectProperty<Date> dueDate;

    public Borrow(int borrowId, int bookId, int userId, String bookTitle, Date borrowedDate, Date dueDate) {
        this.borrowId = new SimpleIntegerProperty(borrowId);
        this.bookId = new SimpleIntegerProperty(bookId);
        this.userId = new SimpleIntegerProperty(userId);
        this.bookTitle = new SimpleStringProperty(bookTitle);
        this.borrowedDate = new SimpleObjectProperty<>(borrowedDate);
        this.dueDate = new SimpleObjectProperty<>(dueDate);
    }

    // Getters and setters for properties
    public IntegerProperty borrowIdProperty() {
        return borrowId;
    }

    public IntegerProperty bookIdProperty() {
        return bookId;
    }

    public StringProperty bookTitleProperty() {
        return bookTitle;
    }

    public ObjectProperty<Date> borrowedDateProperty() {
        return borrowedDate;
    }

    public ObjectProperty<Date> dueDateProperty() {
        return dueDate;
    }

    public IntegerProperty userIdProperty() {
        return userId;
    }

    // Getters and setters for actual values
    public int getBookId() {
        return bookId.get();
    }

    public void setBookId(int bookId) {
        this.bookId.set(bookId);
    }

    public String getBookTitle() {
        return bookTitle.get();
    }

    public int getBorrowId() {
        return borrowId.get();
    }

    public void setBorrowId(int borrowId) {
        this.borrowId.set(borrowId);
    }

    public void setBookTitle(String bookTitle) {
        this.bookTitle.set(bookTitle);
    }

    public Date getBorrowedDate() {
        return borrowedDate.get();
    }

    public void setBorrowedDate(Date borrowedDate) {
        this.borrowedDate.set(borrowedDate);
    }

    public Date getDueDate() {
        return dueDate.get();
    }

    public void setDueDate(Date dueDate) {
        this.dueDate.set(dueDate);
    }

    public int getUserId() {
        return userId.get();
    }

    public void setUserId(int userId) {
        this.userId.set(userId);
    }
    @Override
    public String toString() {
        return "Borrow{" +
                "bookId=" + bookId.get() +
                ", bookTitle=" + bookTitle.get() +
                ", borrowedDate=" + borrowedDate.get() +
                ", dueDate=" + dueDate.get() +
                '}';
    }
}