package com.example.kktea_web.ayesha_2531729;

import com.example.kktea_web.HelloApplication;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

import java.time.LocalDate;
import java.util.ArrayList;

public class U5G5_HygieneAuditController
{
    @javafx.fxml.FXML
    private TableColumn<U5G5_HygieneAudit, String> colFactoryUnitId;
    @javafx.fxml.FXML
    private TextField unitIdTF;
    @javafx.fxml.FXML
    private TableColumn<U5G5_HygieneAudit, LocalDate> colAuditDate;
    @javafx.fxml.FXML
    private TableColumn<U5G5_HygieneAudit, String> colInspectorName;
    @javafx.fxml.FXML
    private TextField inspectorNameTF;
    @javafx.fxml.FXML
    private DatePicker auditDateDP;
    @javafx.fxml.FXML
    private TableView<U5G5_HygieneAudit> hygeneAuditTable;

    @javafx.fxml.FXML
    private ArrayList<U5G5_HygieneAudit> auditList = new ArrayList<>();
    private Employee currentOfficer;

    public void setOfficer(Employee officer) { this.currentOfficer = officer; }
    public void initialize() {
        colFactoryUnitId.setCellValueFactory(new PropertyValueFactory<>("unitId"));
        colInspectorName.setCellValueFactory(new PropertyValueFactory<>("inspectorName"));
        colAuditDate.setCellValueFactory(new PropertyValueFactory<>("auditDate"));
        //auditList = loadBin(BIN_FILE);
        hygeneAuditTable.getItems().setAll(auditList);
    }

    @javafx.fxml.FXML
    public void assignHygeneAuditOA(ActionEvent actionEvent) {
        String unit = unitIdTF.getText().trim();
        String inspector = inspectorNameTF.getText().trim();
        LocalDate date = auditDateDP.getValue();

        if (unit.isEmpty() || inspector.isEmpty() || date == null) {
           // showAlert(Alert.AlertType.ERROR, "Validation Error", "Please enter Unit ID, Inspector Name, and Audit Date.");
            return;
        }
        auditList.add(new U5G5_HygieneAudit(unit, inspector, date));
        //saveBin(BIN_FILE, auditList);
        hygeneAuditTable.getItems().setAll(auditList);

        unitIdTF.clear();
        inspectorNameTF.clear();
        auditDateDP.setValue(null);
        //showAlert(Alert.AlertType.INFORMATION, "Saved", "Factory hygiene audit scheduled.");
    }

    @javafx.fxml.FXML
    public void backToDashboardOA(ActionEvent actionEvent) {  try{
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("/com/example/kktea_web/ayesha_2531729/u5_quality_dashboard_view.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        Stage stage = (Stage)((Node)(actionEvent.getSource())).getScene().getWindow();
        stage.setTitle("Hello!");
        stage.setScene(scene);
        stage.show();
    }catch (Exception e){
        //
    }
    }
}