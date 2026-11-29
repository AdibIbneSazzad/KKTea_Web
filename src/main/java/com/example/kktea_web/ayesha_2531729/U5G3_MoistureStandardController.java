package com.example.kktea_web.ayesha_2531729;

import com.example.kktea_web.HelloApplication;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.stage.Stage;

public class U5G3_MoistureStandardController
{
    @javafx.fxml.FXML
    private Label outputLabel;
    @javafx.fxml.FXML
    private ComboBox<String> selectTeaGradeCombobox;

    private Employee currentOfficer;

    public void setOfficer(Employee officer) {
        this.currentOfficer = officer;
    }

    public void initialize() {
        selectTeaGradeCombobox.getItems().addAll("Grade A (BOP)", "Grade B (GBOP)", "Grade C (Dust)");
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

    @javafx.fxml.FXML
    public void checkMoistureStandardOA(ActionEvent actionEvent) {
        String selectedGrade = selectTeaGradeCombobox.getValue();
        if (selectedGrade == null) {
            outputLabel.setText("Please select a tea grade.");
            return;
        }

        if (selectedGrade.contains("Grade A")) {
            outputLabel.setText("Max Allowed Moisture: 3.0% (Optimal: 2.5% - 3.0%)");
        } else if (selectedGrade.contains("Grade B")) {
            outputLabel.setText("Max Allowed Moisture: 3.5% (Optimal: 3.0% - 3.5%)");
        } else {
            outputLabel.setText("Max Allowed Moisture: 4.0% (Optimal: 3.5% - 4.0%)");
        }
    }
}