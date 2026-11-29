package com.example.kktea_web.ayesha_2531729;

import com.example.kktea_web.HelloApplication;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

import java.io.*;
import java.util.ArrayList;

public class U6G2_TransportCarrierController
{
    @javafx.fxml.FXML
    private TableColumn<U6G2_CarrierAssignment, String> colTeaGrade;
    @javafx.fxml.FXML
    private TableColumn<U6G2_CarrierAssignment,String> colTransport;
    @javafx.fxml.FXML
    private ComboBox<String> transportComboBox;
    @javafx.fxml.FXML
    private ComboBox<String> teaGradeComboBox;
    @javafx.fxml.FXML
    private TableView<U6G2_CarrierAssignment> transportAssignmentTable;

    private ArrayList<U6G2_CarrierAssignment> carrierList = new ArrayList<>();
    private Employee currentOfficer;

    public void setOfficer(Employee officer) { this.currentOfficer = officer; }
    private static final String BIN_FILE = "u6g2_carriers.bin";
    public void initialize() {
        colTeaGrade.setCellValueFactory(new PropertyValueFactory<>("teaGrade"));
        colTransport.setCellValueFactory(new PropertyValueFactory<>("carrier"));

        teaGradeComboBox.getItems().addAll("GBOP", "OF", "Dust");
        transportComboBox.getItems().addAll("Sundarban Logistics", "SA Paribahan Cargo", "KK Estate Fleet");

        carrierList = loadBin(BIN_FILE);
        transportAssignmentTable.getItems().setAll(carrierList);
    }

    @javafx.fxml.FXML
    public void backToDashboardOA(ActionEvent actionEvent) { try{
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
    public void assignTransportCarrierOA(ActionEvent actionEvent) {
        String grade = teaGradeComboBox.getValue();
        String carrier = transportComboBox.getValue();
        if (grade == null || carrier == null) {
            //showAlert(Alert.AlertType.ERROR, "Validation Error", "Select both Tea Grade and Transport Carrier.");
            return;
        }
        carrierList.add(new U6G2_CarrierAssignment(grade, carrier));
        saveBin(BIN_FILE, carrierList);
        transportAssignmentTable.getItems().setAll(carrierList);
        //showAlert(Alert.AlertType.INFORMATION, "Assigned", "Transport carrier assigned.");
    }
    private void saveBin(String filename, ArrayList<?> list) {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(filename))) {
            out.writeObject(list);
        } catch (IOException e) { showAlert(Alert.AlertType.ERROR, "Save Error", e.getMessage()); }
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
