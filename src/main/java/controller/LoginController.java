package controller;

import app.MainApp;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

import java.io.IOException;

public class LoginController {

    @FXML private TextField usernameField;
    @FXML private PasswordField passwordField;
    @FXML private ComboBox<String> roleComboBox;
    @FXML private Label errorLabel;
    @FXML private Button loginButton;

    private static String loggedInUsername;
    private static String loggedInRole;

    @FXML
    public void initialize() {
        roleComboBox.getItems().addAll(
                "Administrator",
                "Doctor",
                "Receptionist",
                "Pharmacist",
                "Accountant"
        );

        usernameField.textProperty().addListener((obs, oldVal, newVal) -> clearError());
        passwordField.textProperty().addListener((obs, oldVal, newVal) -> clearError());
        roleComboBox.valueProperty().addListener((obs, oldVal, newVal) -> clearError());
    }

    @FXML
    private void handleLogin() {
        String username = usernameField.getText().trim();
        String password = passwordField.getText();
        String role = roleComboBox.getValue();

        if (username.isEmpty() || password.isEmpty()) {
            showError("Please enter both username and password.");
            return;
        }

        if (role == null || role.isEmpty()) {
            showError("Please select your role.");
            return;
        }

        if (!authenticate(username, password, role)) {
            showError("Invalid username, password, or role.");
            return;
        }

        loggedInUsername = username;
        loggedInRole = role;

        try {
            MainApp.showScreen("/view/MainLayout.fxml", 1360, 840);
        } catch (IOException e) {
            showError("Failed to load main workspace: " + e.getMessage());
            e.printStackTrace();
        }
    }

    /**
     * Replace the body of this method with your authentication logic from model.Login.
     */
    private boolean authenticate(String username, String password, String role) {
        return switch (role) {
            case "Administrator" -> username.equals("admin") && password.equals("1234");
            case "Doctor"        -> username.equals("doctor") && password.equals("1234");
            case "Receptionist"  -> username.equals("reception") && password.equals("1234");
            case "Pharmacist"    -> username.equals("pharmacy") && password.equals("1234");
            case "Accountant"    -> username.equals("accountant") && password.equals("1234");
            default              -> false;
        };
    }

    private void showError(String message) {
        errorLabel.setText(message);
        errorLabel.setVisible(true);
        errorLabel.setManaged(true);
    }

    private void clearError() {
        errorLabel.setVisible(false);
        errorLabel.setManaged(false);
    }

    public static String getLoggedInUsername() {
        return loggedInUsername;
    }

    public static String getLoggedInRole() {
        return loggedInRole;
    }
}