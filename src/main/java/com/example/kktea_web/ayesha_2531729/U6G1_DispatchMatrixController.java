package com.example.kktea_web.ayesha_2531729;

import com.example.kktea_web.HelloApplication;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

import java.io.File;
import java.io.FileInputStream;
import java.io.ObjectInputStream;
import java.time.LocalDate;
import java.util.ArrayList;

public class U6G1_DispatchMatrixController
{
    @javafx.fxml.FXML
    private DatePicker dispatchDateDP;
    @javafx.fxml.FXML
    private TableColumn<U6G1_DispatchMatrix, String> colTeaGarde;
    @javafx.fxml.FXML
    private TableView<U6G1_DispatchMatrix> dispatchScheduleTable;
    @javafx.fxml.FXML
    private ComboBox<String> selectTeaGradeComboBox;
    @javafx.fxml.FXML
    private TableColumn<U6G1_DispatchMatrix, String> colWarehouse;
    @javafx.fxml.FXML
    private ComboBox<String> selectWarehouseComboBox;
    @javafx.fxml.FXML
    private TableColumn<U6G1_DispatchMatrix, LocalDate> colDispatchDate;

    @javafx.fxml.FXML
    private static final String BIN_FILE = "u6g1_dispatch_matrix.bin";
    private ArrayList<U6G1_DispatchMatrix> scheduleList = new ArrayList<>();
    private Employee currentOfficer;

    public void setOfficer(Employee officer) { this.currentOfficer = officer; }
    public void initialize() {
        colDispatchDate.setCellValueFactory(new PropertyValueFactory<>("dispatchDate"));
        colWarehouse.setCellValueFactory(new PropertyValueFactory<>("warehouse"));
        colTeaGarde.setCellValueFactory(new PropertyValueFactory<>("teaGrade"));

        selectWarehouseComboBox.getItems().addAll("Srimangal Depot", "Chattogram Port Hub", "Dhaka Central");
        selectTeaGradeComboBox.getItems().addAll( "GBOP", "OF", "Dust");

        scheduleList = loadBin(BIN_FILE);
        dispatchScheduleTable.getItems().setAll(scheduleList);

    }

    @javafx.fxml.FXML
    public void BackToDashboardOA(ActionEvent actionEvent) { try{
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("/com/example/kktea_web/ayesha_2531729/u6_sales_dashboard_view.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        Stage stage = (Stage)((Node)(actionEvent.getSource())).getScene().getWindow();
        stage.setTitle("Hello!");
        stage.setScene(scene);
        stage.show();
    }catch (Exception e){
        //
    }
    }

    @javafx.fxml.FXML
    public void generateDispatchScheduleOA(ActionEvent actionEvent) {
        LocalDate date = dispatchDateDP.getValue();
        String warehouse = selectWarehouseComboBox.getValue();
        String grade = selectTeaGradeComboBox.getValue();

        if (date == null || warehouse == null || grade == null) {
            //showAlert(Alert.AlertType.ERROR, "Validation Error", "Select Dispatch Date, Warehouse, and Tea Grade.");
            return;
        }
        scheduleList.add(new U6G1_DispatchMatrix(date, warehouse, grade));
       // saveBin(BIN_FILE, scheduleList);
        dispatchScheduleTable.getItems().setAll(scheduleList);
        //showAlert(Alert.AlertType.INFORMATION, "Saved", "Dispatch schedule entry added.");
    }
    @SuppressWarnings("unchecked")
    private <T> ArrayList<T> loadBin(String filename) {
        File f = new File(filename);
        if (!f.exists()) return new ArrayList<>();
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(f))) {
            return (ArrayList<T>) in.readObject();
        } catch (Exception e) { return new ArrayList<>(); }
    }

    private void showAlert(Alert.AlertType type, String title, String msg) {
        Alert a = new Alert(type); a.setTitle(title); a.setHeaderText(null); a.setContentText(msg); a.showAndWait();
    }
}