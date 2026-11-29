package com.example.kktea_web.ayesha_2531729;

import com.example.kktea_web.HelloApplication;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

import java.time.LocalDate;

public class U6G7_ApplyForLeaveController {

    @javafx.fxml.FXML
    private ComboBox<String> leaveTypeComboBox;
    @javafx.fxml.FXML
    private TextField reasonTF;
    @javafx.fxml.FXML
    private DatePicker startDateDP;
    @javafx.fxml.FXML
    private DatePicker endDateDP;
    @javafx.fxml.FXML
    private TableView<U6G7_LeaveApplication> leaveTable;
    @javafx.fxml.FXML
    private TableColumn<U6G7_LeaveApplication, String> colLeaveType;
    @javafx.fxml.FXML
    private TableColumn<U6G7_LeaveApplication, LocalDate> colStartDate;
    @javafx.fxml.FXML
    private TableColumn<U6G7_LeaveApplication, LocalDate> colEndDate;
    @javafx.fxml.FXML
    private TableColumn<U6G7_LeaveApplication, String> colReason;
    @javafx.fxml.FXML
    private TableColumn<U6G7_LeaveApplication, String> colStatus;

    private static final ObservableList<U6G7_LeaveApplication> leaveList = FXCollections.observableArrayList();

    @javafx.fxml.FXML
    public void initialize() {
        colLeaveType.setCellValueFactory(new PropertyValueFactory<>("leaveType"));
        colStartDate.setCellValueFactory(new PropertyValueFactory<>("startDate"));
        colEndDate.setCellValueFactory(new PropertyValueFactory<>("endDate"));
        colReason.setCellValueFactory(new PropertyValueFactory<>("reason"));
        colStatus.setCellValueFactory(new PropertyValueFactory<>("status"));

        leaveTypeComboBox.getItems().addAll(
                "Casual Leave",
                "Sick Leave",
                "Annual Leave",
                "Emergency Leave"
        );

        leaveTable.setItems(leaveList);
    }

    @javafx.fxml.FXML
    public void submitLeaveOA(ActionEvent actionEvent) {
        String type = leaveTypeComboBox.getValue();
        LocalDate start = startDateDP.getValue();
        LocalDate end = endDateDP.getValue();
        String reason = reasonTF.getText().trim();

        if (type == null || type.isEmpty() || start == null || end == null || reason.isEmpty()) {
            showAlert("Please fill in Leave Type, Start Date, End Date, and Reason.");
            return;
        }

        if (end.isBefore(start)) {
            showAlert("End Date cannot be before Start Date.");
            return;
        }

        leaveList.add(new U6G7_LeaveApplication(type, start, end, reason, "Pending"));

        leaveTypeComboBox.setValue(null);
        startDateDP.setValue(null);
        endDateDP.setValue(null);
        reasonTF.clear();
    }

    @javafx.fxml.FXML
    public void backToDashboardOA(ActionEvent actionEvent) {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("/com/example/kktea_web/ayesha_2531729/u6_sales_dashboard_view.fxml"));
            Scene scene = new Scene(fxmlLoader.load());
            Stage stage = (Stage) ((Node) (actionEvent.getSource())).getScene().getWindow();
            stage.setTitle("Sales & Distribution Officer Dashboard");
            stage.setScene(scene);
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void showAlert(String msg) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setHeaderText(null);
        alert.setContentText(msg);
        alert.showAndWait();
    }
}