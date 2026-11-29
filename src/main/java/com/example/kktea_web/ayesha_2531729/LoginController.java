package com.example.kktea_web.ayesha_2531729;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;

public class LoginController {

    @FXML
    private TextField userIdTextField;
    @FXML
    private PasswordField passwordField;

    @FXML
    public void initialize() {
    }

    @FXML
    public void handleLoginButton(ActionEvent actionEvent) {
        String id = userIdTextField.getText();
        String pass = passwordField.getText();

        if (!User.validateUserID(id)) {
            Alert myAlert = new Alert(Alert.AlertType.ERROR);
            myAlert.setContentText("User ID must be a 5-digit alphanumeric identifier!");
            myAlert.show();
            return;
        }

        if (!User.validatePassword(pass)) {
            Alert myAlert = new Alert(Alert.AlertType.ERROR);
            myAlert.setContentText("Password must meet the required pattern!");
            myAlert.show();
            return;
        }

        if (id.startsWith("QC")) {
            loadDashboard(actionEvent, "/com/example/kktea_web/ayesha_2531729/u5_quality_dashboard_view.fxml", "Quality & Compliance Officer Dashboard");
        } else if (id.startsWith("SD")) {
            loadDashboard(actionEvent, "/com/example/kktea_web/ayesha_2531729/u6_sales_dashboard_view.fxml", "Sales & Distribution Officer Dashboard");
        } else {
            showAlert(Alert.AlertType.ERROR, "Login Failed", "Invalid User Credentials or Unknown Role!");
        }
    }

    private void loadDashboard(ActionEvent event, String fxmlPath, String title) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(fxmlPath));
            Parent root = loader.load();
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.setTitle(title);
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
            showAlert(Alert.AlertType.ERROR, "Page Error", "Could not load the requested Dashboard view.");
        }
    }

    private void showAlert(Alert.AlertType alertType, String title, String content) {
        Alert alert = new Alert(alertType);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(content);
        alert.showAndWait();
    }
}