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

public class U5G4_ApplyForLeaveController {

    @javafx.fxml.FXML
    private TextField employeeIdTF;
    @javafx.fxml.FXML
    private ComboBox<String> leaveTypeComboBox;
    @javafx.fxml.FXML
    private DatePicker startDateDP;
    @javafx.fxml.FXML
    private DatePicker endDateDP;
    @javafx.fxml.FXML
    private TableView<U5G4_LeaveApplication> applyLeaveTable;
    @javafx.fxml.FXML
    private TableColumn<U5G4_LeaveApplication, String> colEmpId;
    @javafx.fxml.FXML
    private TableColumn<U5G4_LeaveApplication, String> colLeaveType;
    @javafx.fxml.FXML
    private TableColumn<U5G4_LeaveApplication, LocalDate> colStartDate;
    @javafx.fxml.FXML
    private TableColumn<U5G4_LeaveApplication, LocalDate> colEndDate;
    @javafx.fxml.FXML
    private TableColumn<U5G4_LeaveApplication, String> colStatus;

    private static final ObservableList<U5G4_LeaveApplication> leaveList = FXCollections.observableArrayList();

    @javafx.fxml.FXML
    public void initialize() {
        colEmpId.setCellValueFactory(new PropertyValueFactory<>("employeeId"));
        colLeaveType.setCellValueFactory(new PropertyValueFactory<>("leaveType"));
        colStartDate.setCellValueFactory(new PropertyValueFactory<>("startDate"));
        colEndDate.setCellValueFactory(new PropertyValueFactory<>("endDate"));
        colStatus.setCellValueFactory(new PropertyValueFactory<>("status"));

        leaveTypeComboBox.getItems().addAll("Casual Leave", "Sick Leave", "Annual Leave", "Emergency Leave");
        applyLeaveTable.setItems(leaveList);
    }

    @javafx.fxml.FXML
    public void applyforLeaveOA(ActionEvent actionEvent) {
        String empId = employeeIdTF.getText().trim();
        String type = leaveTypeComboBox.getValue();
        LocalDate start = startDateDP.getValue();
        LocalDate end = endDateDP.getValue();

        if (empId.isEmpty() || type == null || start == null || end == null) {
            showAlert("Please fill in all fields before submitting.");
            return;
        }
        if (end.isBefore(start)) {
            showAlert("End date cannot be earlier than start date.");
            return;
        }

        U5G4_LeaveApplication application = new U5G4_LeaveApplication(empId, type, start, end, "N/A", "Pending");
        leaveList.add(application);

        employeeIdTF.clear();
        leaveTypeComboBox.setValue(null);
        startDateDP.setValue(null);
        endDateDP.setValue(null);
    }

    @javafx.fxml.FXML
    public void backToDashboardOA(ActionEvent actionEvent) {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("/com/example/kktea_web/ayesha_2531729/u5_quality_dashboard_view.fxml"));
            Scene scene = new Scene(fxmlLoader.load());
            Stage stage = (Stage) ((Node) (actionEvent.getSource())).getScene().getWindow();
            stage.setTitle("Quality & Compliance Officer Dashboard");
            stage.setScene(scene);
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void showAlert(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}