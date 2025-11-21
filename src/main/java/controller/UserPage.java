package controller;

import dao.*;
import model.*;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import com.jfoenix.controls.JFXTextField;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.HBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Alert; // Import Alert
import javafx.scene.control.cell.PropertyValueFactory;

import java.sql.Date;
import java.util.List;



public class UserPage {

    @FXML
    private AnchorPane availableBooksPane;

    @FXML
    private AnchorPane borrowBooksPane;

    @FXML
    private HBox borrowandreturnhbox;

    @FXML
    private TableColumn<?, ?> colAuthor;

    @FXML
    private TableColumn<?, ?> colBookID;

    @FXML
    private TableColumn<?, ?> colBookTitle;

    @FXML
    private TableColumn<Borrow, Date> colBorrowedDateUser;

    @FXML
    private TableColumn<?, ?> colBurrowedDateReturnTable;

    @FXML
    private TableColumn<?, ?> colDueDateReturnTable;

    @FXML
    private TableColumn<Borrow, Date> colDueDateUser;

    @FXML
    private TableColumn<?, ?> colGenre;

    @FXML
    private TableColumn<?, ?> colQuantity;

    @FXML
    private TableColumn<Borrow, Integer> colbookIduser;

    @FXML
    private TableColumn<Borrow, String> colbookTitleUser;

    @FXML
    private TableColumn<?, ?> colbookidreturnTable;

    @FXML
    private TableColumn<?, ?> colborrowIdReturnTable;

    @FXML
    private JFXTextField fieldsearchbyBooktitle;

    @FXML
    private Label lblfineAmount;

    @FXML
    private AnchorPane myProfilePane;

    @FXML
    private AnchorPane mybooksPane;

    @FXML
    private TableView<Borrow> mybookstableUser;

    @FXML
    private AnchorPane payFInePane;

    @FXML
    private TableView<?> payFineTable;

    @FXML
    private AnchorPane returnBookPane;

    @FXML
    private HBox myProfilehboxPane;

    @FXML
    private TableView<?> returnbookTable;

    @FXML
    private TableView<Book> tablebookavailabitiy;

    @FXML
    private JFXTextField txtBookIdborrowBook;

    @FXML
    private DatePicker txtBorrowdate;

    @FXML
    private JFXTextField txtnumdays;

    @FXML
    private TextField txtpaymountAmountFine;

    @FXML
    private JFXTextField txtuserContact;

    @FXML
    private JFXTextField txtuserId;

    @FXML
    private JFXTextField txtuserIdborrowBook;

    @FXML
    private JFXTextField txtuserName;

    @FXML
    private JFXTextField txtusermemDate;


    @FXML
    private HBox viewbooksUservbox;

    private BorrowDAO borrowDAO;
    private BookDAO bookDAO;
    private ObservableList<Book> bookList;


    public UserPage() {
        borrowDAO = new BorrowDAO();
        bookDAO = new BookDAO();

    }

    @FXML
    public void initialize() {
        // Initialize the table columns
        colbookIduser.setCellValueFactory(new PropertyValueFactory<>("bookId"));
        colbookTitleUser.setCellValueFactory(new PropertyValueFactory<>("bookTitle"));
        colBorrowedDateUser.setCellValueFactory(new PropertyValueFactory<>("borrowedDate"));
        colDueDateUser.setCellValueFactory(new PropertyValueFactory<>("dueDate"));

        colBookID.setCellValueFactory(new PropertyValueFactory<>("bookId"));
        colBookTitle.setCellValueFactory(new PropertyValueFactory<>("title"));
        colAuthor.setCellValueFactory(new PropertyValueFactory<>("author"));
        colGenre.setCellValueFactory(new PropertyValueFactory<>("genre"));
        colQuantity.setCellValueFactory(new PropertyValueFactory<>("quantity"));

        loadAvailableBooks();
        setupSearchFilter();
    }

    private void loadAvailableBooks() {
        // Fetch available books from the database
        List<Book> books = bookDAO.getAllBooks();
        bookList = FXCollections.observableArrayList(books);
        tablebookavailabitiy.setItems(bookList);
    }

    private void setupSearchFilter() {
        fieldsearchbyBooktitle.textProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue == null || newValue.trim().isEmpty()) {
                // Reset table to original book list when search bar is empty
                tablebookavailabitiy.setItems(bookList);
            } else {
                // Filter book list based on title
                ObservableList<Book> filteredList = bookList.filtered(
                        book -> book.getTitle().toLowerCase().contains(newValue.toLowerCase())
                );
                tablebookavailabitiy.setItems(filteredList);
            }
        });
    }

    @FXML
    void ResetOnAction(ActionEvent event) {

    }

    @FXML
    void ReturnBooksOnAction(ActionEvent event) {
        clearallPanes();
        borrowandreturnhbox.setVisible(true);
        returnBookPane.setVisible(true);

    }

    @FXML
    void availableBooksOnActionUser(ActionEvent event) {
        clearallPanes();
        viewbooksUservbox.setVisible(true);
        availableBooksPane.setVisible(true);

    }

    @FXML
    void borrowBooksOnAction(ActionEvent event) {
        clearallPanes();
        borrowandreturnhbox.setVisible(true);
        borrowBooksPane.setVisible(true);


    }

    @FXML
    void borrowOnAction(ActionEvent event) {
        try {
            // Gather data from input fields
            int bookId = Integer.parseInt(txtBookIdborrowBook.getText());
            int userId = Integer.parseInt(txtuserIdborrowBook.getText());
            java.sql.Date borrowDate = java.sql.Date.valueOf(txtBorrowdate.getValue());
            int numDays = Integer.parseInt(txtnumdays.getText());

            // Validate the data (basic validation)
            if (bookId <= 0 || userId <= 0 || borrowDate == null || numDays <= 0) {
                showAlert("Invalid Input", "Please enter valid positive numbers for all fields.");
                return;
            }

            // Calculate due date
            long dueDateMillis = borrowDate.getTime() + (numDays * 24L * 60 * 60 * 1000);
            java.sql.Date dueDate = new java.sql.Date(dueDateMillis);


            // Create a new Borrow object
            Borrow borrow = new Borrow(0, bookId, userId, "", borrowDate, dueDate); // Pass empty string for bookTitle

            // Insert the borrow record into the database
            boolean success = borrowDAO.insertBorrowRecord(borrow);

            if (success) {
                showAlert("Success", "Book borrowed successfully!");
                // Clear the input fields after successful insertion
                txtBookIdborrowBook.clear();
                txtuserIdborrowBook.clear();
                txtBorrowdate.setValue(null);
                txtnumdays.clear();
                loadBorrowedBooks(userId);
            } else {
                showAlert("Error", "Failed to borrow the book. Please try again.");
            }
        } catch (NumberFormatException e) {
            showAlert("Invalid Input", "Please enter valid numbers for all fields.");
        } catch (Exception e) {
            e.printStackTrace();
            showAlert("Error", "An unexpected error occurred. Please try again.");
        }
    }

    @FXML
    void myBooksOnActionUser(ActionEvent event) {
        clearallPanes();
        viewbooksUservbox.setVisible(true);
        mybooksPane.setVisible(true);

        // Load borrowed books for the logged-in user
        int loggedInUserId = Integer.parseInt(txtuserId.getText()); // Assuming the logged-in user's ID is stored in txtuserId
        loadBorrowedBooks(loggedInUserId);

    }

    private void loadBorrowedBooks(int userId) {
        // Fetch borrowed books for the user
        List<Borrow> borrowedBooks = borrowDAO.getBorrowedBooksByUserId(userId);
        // Debug: Print borrowed books
        for (Borrow borrow : borrowedBooks) {
            System.out.println("Book ID: " + borrow.getBookId() +
                    ", Due Date: " + borrow.getDueDate() +
                    ", Borrowed Date: " + borrow.getBorrowedDate());
        }

        // Convert the list to an observable list
        ObservableList<Borrow> borrowedBooksList = FXCollections.observableArrayList(borrowedBooks);

        // Set the items in the table
        mybookstableUser.setItems(borrowedBooksList);
        System.out.println("Items in table: " + mybookstableUser.getItems());

    }

    @FXML
    void payFineOnAction(ActionEvent event) {
        clearallPanes();
        borrowandreturnhbox.setVisible(true);
        payFInePane.setVisible(true);

    }

    @FXML
    void returnOnAction(ActionEvent event) {

    }

    @FXML
    void showBorrowAndReturnButtons(ActionEvent event) {
        clearallPanes();
        borrowandreturnhbox.setVisible(true);
        borrowBooksPane.setVisible(true);

    }

    @FXML
    void showViewMyProfileButtons(ActionEvent event) {
        clearallPanes();
        myProfilehboxPane.setVisible(true);
        myProfilePane.setVisible(true);
    }

    @FXML
    void showMyProfileOnAction(ActionEvent event){
        clearallPanes();
        myProfilehboxPane.setVisible(true);
        myProfilePane.setVisible(true);
    }


    @FXML
    void showViewUserBooksButtons(ActionEvent event) {
        clearallPanes();
        viewbooksUservbox.setVisible(true);
        mybooksPane.setVisible(true);
    }

    public void setUserDetails(int userId) {
        UserDAO userDAO = new UserDAO();
        User user = userDAO.getUserDetails(userId); // Fetch user details using user_id

        if (user != null) {
            // Populate the fields with the user's details
            txtuserId.setText(String.valueOf(user.getUserId()));
            txtuserName.setText(user.getName());
            txtuserContact.setText(user.getContact());
            txtusermemDate.setText(user.getMembershipDate().toString());
        } else {
            showAlert("Error", "Failed to retrieve user details.");
        }
    }

    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    private void clearallPanes() {
        availableBooksPane.setVisible(false);
        borrowBooksPane.setVisible(false);
        myProfilePane.setVisible(false);
        mybooksPane.setVisible(false);
        payFInePane.setVisible(false);
        returnBookPane.setVisible(false);
        myProfilehboxPane.setVisible(false);
        borrowandreturnhbox.setVisible(false);
        viewbooksUservbox.setVisible(false);
    }




}

