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

public class U6G3_PostponeShipmentController {

    @javafx.fxml.FXML
    private ComboBox<String> teaGradeComboBox;
    @javafx.fxml.FXML
    private DatePicker newShipmentDateDP;
    @javafx.fxml.FXML
    private TableView<U6G3_ShipmentPostpone> postponnedShipmentTable;
    @javafx.fxml.FXML
    private TableColumn<U6G3_ShipmentPostpone, String> colTeaGrade;
    @javafx.fxml.FXML
    private TableColumn<U6G3_ShipmentPostpone, LocalDate> colNewDateForShipment;

    private static final ObservableList<U6G3_ShipmentPostpone> shipmentList = FXCollections.observableArrayList();

    @javafx.fxml.FXML
    public void initialize() {
        colTeaGrade.setCellValueFactory(new PropertyValueFactory<>("teaGrade"));
        colNewDateForShipment.setCellValueFactory(new PropertyValueFactory<>("newShipmentDate"));

        teaGradeComboBox.getItems().addAll(
                "BOP (Broken Orange Pekoe)",
                "GBOP (Golden Broken Orange Pekoe)",
                "OF (Orange Fannings)",
                "PD (Pekoe Dust)",
                "Dust"
        );

        postponnedShipmentTable.setItems(shipmentList);
    }

    @javafx.fxml.FXML
    public void updateShipmentDateOA(ActionEvent actionEvent) {
        String grade = teaGradeComboBox.getValue();
        LocalDate newDate = newShipmentDateDP.getValue();

        if (grade == null || grade.isEmpty() || newDate == null) {
            showAlert("Please select a Tea Grade and a New Shipment Date.");
            return;
        }

        if (newDate.isBefore(LocalDate.now())) {
            showAlert("New shipment date cannot be in the past.");
            return;
        }

        shipmentList.add(new U6G3_ShipmentPostpone(grade, newDate));

        teaGradeComboBox.setValue(null);
        newShipmentDateDP.setValue(null);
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