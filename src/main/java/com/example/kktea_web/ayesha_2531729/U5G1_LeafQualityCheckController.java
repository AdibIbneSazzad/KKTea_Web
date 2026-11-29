package com.example.kktea_web.ayesha_2531729;

import com.example.kktea_web.HelloApplication;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

import java.io.File;
import java.io.FileWriter;
import java.time.LocalDate;

public class U5G1_LeafQualityCheckController {

    @javafx.fxml.FXML
    private TextField weightTF;
    @javafx.fxml.FXML
    private TableView<U5G1_LeafQualityCheck> leafQualityTableView;
    @javafx.fxml.FXML
    private TextField fineLeafTF;
    @javafx.fxml.FXML
    private ComboBox<String> calcGradeCombobox;
    @javafx.fxml.FXML
    private TableColumn<U5G1_LeafQualityCheck, String> colLotNo;
    @javafx.fxml.FXML
    private TextField lotNoTF;
    @javafx.fxml.FXML
    private TableColumn<U5G1_LeafQualityCheck, String> colGrade;
    @javafx.fxml.FXML
    private TableColumn<U5G1_LeafQualityCheck, Double> colWeight;
    @javafx.fxml.FXML
    private TableColumn<U5G1_LeafQualityCheck, Float> colFineLeaf;
    @javafx.fxml.FXML
    private ComboBox<String> gardenSectionCombobox;
    @javafx.fxml.FXML
    private TableColumn<U5G1_LeafQualityCheck, String> colSection;

    @javafx.fxml.FXML
    public void initialize() {
        colLotNo.setCellValueFactory(new PropertyValueFactory<>("lotNo"));
        colSection.setCellValueFactory(new PropertyValueFactory<>("gardenSection"));
        colWeight.setCellValueFactory(new PropertyValueFactory<>("weightKg"));
        colFineLeaf.setCellValueFactory(new PropertyValueFactory<>("fineLeafPct"));
        colGrade.setCellValueFactory(new PropertyValueFactory<>("calculatedGrade"));

        gardenSectionCombobox.getItems().addAll("North Block", "South Block", "East Slope", "West Valley");
        calcGradeCombobox.getItems().addAll("Grade A (Premium)", "Grade B (Standard)", "Grade C (Coarse)");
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

    @javafx.fxml.FXML
    public void AddRecordOA(ActionEvent actionEvent) {
        try {
            String lotNo = lotNoTF.getText().trim();
            String section = gardenSectionCombobox.getValue();
            double weight = Double.parseDouble(weightTF.getText().trim());
            float fineLeaf = Float.parseFloat(fineLeafTF.getText().trim());
            String selectedGrade = calcGradeCombobox.getValue();

            if (lotNo.isEmpty() || section == null || selectedGrade == null) {
                showAlert("Please fill in Lot No, Garden Section, and Calculated Grade.");
                return;
            }

            U5G1_LeafQualityCheck record = new U5G1_LeafQualityCheck(
                    lotNo, section, weight, fineLeaf, selectedGrade, LocalDate.now(), null
            );

            leafQualityTableView.getItems().add(record);

            File f = new File("QualityChecks.txt");
            FileWriter fw = f.exists() ? new FileWriter(f, true) : new FileWriter(f);
            fw.write(record.getLotNo() + "," + record.getGardenSection() + "," + record.getWeightKg() + "," + record.getFineLeafPct() + "," + record.getCalculatedGrade() + "\n");
            fw.close();

            lotNoTF.clear();
            weightTF.clear();
            fineLeafTF.clear();
            calcGradeCombobox.setValue(null);
        } catch (NumberFormatException e) {
            showAlert("Weight and Fine Leaf % must be valid numbers.");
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