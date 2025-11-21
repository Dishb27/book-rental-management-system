package controller;

import com.jfoenix.controls.JFXTextField;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import model.User;
import dao.UserDAO;

import java.sql.Date;

public class Create {

    @FXML
    private JFXTextField txtname;

    @FXML
    private JFXTextField txtid;

    @FXML
    private JFXTextField txtcontact;

    @FXML
    private JFXTextField txtmembershipdate;

    @FXML
    void initialize() {
        try {
            UserDAO userDAO = new UserDAO();
            int nextId = userDAO.getNextMemberId();
            txtid.setText(String.valueOf(nextId));
            txtid.setDisable(true);
        } catch (Exception e) {
            e.printStackTrace();
            txtid.setText("Error");
        }
    }

    @FXML
    void createOnAction(ActionEvent event) {
        String name = txtname.getText().trim();
        String contact = txtcontact.getText().trim();
        String membershipDateStr = txtmembershipdate.getText().trim();

        if (name.isEmpty() || contact.isEmpty() || membershipDateStr.isEmpty()) {
            showAlert("Input Error", "Please fill in all fields except ID.");
            return;
        }

        try {
            Date membershipDate = Date.valueOf(membershipDateStr); // expects yyyy-mm-dd

            User newUser = new User(0, name, contact, membershipDate, "Member", "Active"); // ID auto
            UserDAO userDAO = new UserDAO();
            userDAO.addUser(newUser);

            showAlert("Success", "Account created successfully!");
            clearFields();

            // Refresh next available ID
            int nextId = userDAO.getNextMemberId();
            txtid.setText(String.valueOf(nextId));

        } catch (IllegalArgumentException e) {
            showAlert("Input Error", "Date format must be yyyy-mm-dd.");
        } catch (Exception e) {
            showAlert("Error", "Failed to create account: " + e.getMessage());
            e.printStackTrace();
        }
    }

    @FXML
    void resetOnAction(ActionEvent event) {
        clearFields();
        try {
            UserDAO userDAO = new UserDAO();
            int nextId = userDAO.getNextMemberId();
            txtid.setText(String.valueOf(nextId));
        } catch (Exception e) {
            e.printStackTrace();
            txtid.setText("");
        }
    }

    private void clearFields() {
        txtname.clear();
        txtcontact.clear();
        txtmembershipdate.clear();
        // Don't clear txtid as it shows next available ID
    }

    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
