package com.example.kktea_web.ayesha_2531729;

import com.example.kktea_web.HelloApplication;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.chart.PieChart;
import javafx.stage.Stage;

public class U5G7_QualityGradeChartController {

    @javafx.fxml.FXML
    private PieChart gradePieChart;

    private ObservableList<PieChart.Data> myList = FXCollections.observableArrayList();

    @javafx.fxml.FXML
    public void initialize() {
    }

    @javafx.fxml.FXML
    public void loadChartOA(ActionEvent actionEvent) {
        myList.clear();
        myList.add(new PieChart.Data("Grade A (BOP)", 10));
        myList.add(new PieChart.Data("Grade B (GBOP)", 6));
        myList.add(new PieChart.Data("Grade C (Dust)", 4));

        gradePieChart.setData(myList);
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
}