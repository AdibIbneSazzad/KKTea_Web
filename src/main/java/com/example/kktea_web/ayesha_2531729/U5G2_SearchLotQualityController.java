package com.example.kktea_web.ayesha_2531729;

import com.example.kktea_web.HelloApplication;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

import java.io.File;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Scanner;

public class U5G2_SearchLotQualityController {

    @javafx.fxml.FXML
    private TableColumn<U5G1_LeafQualityCheck, String> colCalculatedGrade;
    @javafx.fxml.FXML
    private TableView<U5G1_LeafQualityCheck> lotSearchResultTable;
    @javafx.fxml.FXML
    private TableColumn<U5G1_LeafQualityCheck, String> colLotId;
    @javafx.fxml.FXML
    private TextField searchLotIdTF;

    private ArrayList<U5G1_LeafQualityCheck> allLots = new ArrayList<>();
    private Employee currentOfficer;

    public void setOfficer(Employee officer) {
        this.currentOfficer = officer;
    }

    @javafx.fxml.FXML
    public void initialize() {
        colLotId.setCellValueFactory(new PropertyValueFactory<>("lotNo"));
        colCalculatedGrade.setCellValueFactory(new PropertyValueFactory<>("calculatedGrade"));

        try {
            File f = new File("QualityChecks.txt");
            if (!f.exists()) return;

            Scanner s = new Scanner(f);
            while (s.hasNextLine()) {
                String str = s.nextLine().trim();
                if (str.isEmpty()) continue;

                String lotNo, section, grade;
                double weight;
                float fineLeaf;

                if (str.contains("|")) {
                    // Parses: Lot: L101 | Section: West Valley | Weight: 23.00 kg | Fine Leaf: 90.0% | Grade: ...
                    String[] parts = str.split("\\|");
                    if (parts.length < 5) continue;

                    lotNo = parts[0].replace("Lot:", "").trim();
                    section = parts[1].replace("Section:", "").trim();
                    weight = Double.parseDouble(parts[2].replace("Weight:", "").replace("kg", "").trim());
                    fineLeaf = Float.parseFloat(parts[3].replace("Fine Leaf:", "").replace("%", "").trim());
                    grade = parts[4].replace("Grade:", "").trim();
                } else {
                    // Parses: L101,West Valley,23.0,90.0,Grade A
                    String[] tokens = str.split(",");
                    if (tokens.length < 5) continue;

                    lotNo = tokens[0].trim();
                    section = tokens[1].trim();
                    weight = Double.parseDouble(tokens[2].trim());
                    fineLeaf = Float.parseFloat(tokens[3].trim());
                    grade = tokens[4].trim();
                }

                U5G1_LeafQualityCheck record = new U5G1_LeafQualityCheck(
                        lotNo, section, weight, fineLeaf, grade, LocalDate.now(), null
                );
                allLots.add(record);
                lotSearchResultTable.getItems().add(record);
            }
            s.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @javafx.fxml.FXML
    public void BackToDashboardOA(ActionEvent actionEvent) {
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
    public void SearchQualityOA(ActionEvent actionEvent) {
        String query = searchLotIdTF.getText().trim();

        ArrayList<U5G1_LeafQualityCheck> matched = new ArrayList<>();

        for (U5G1_LeafQualityCheck item : allLots) {
            if (query.isEmpty() || item.getLotNo().equalsIgnoreCase(query)) {
                matched.add(item);
            }
        }
        lotSearchResultTable.getItems().setAll(matched);
    }
}