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

public class U6G4_WarehouseStockChartController
{
    @javafx.fxml.FXML
    private PieChart warehouseStockPieChart;

    @javafx.fxml.FXML
    private ObservableList<PieChart.Data> myList = FXCollections.observableArrayList();
    public void initialize() {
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

    @javafx.fxml.FXML
    public void loadChartOA(ActionEvent actionEvent) {
        myList.clear();
        myList.add(new PieChart.Data("BOP Grade", 45));
        myList.add(new PieChart.Data("GBOP Grade", 30));
        myList.add(new PieChart.Data("Dust & Fannings", 25));

        warehouseStockPieChart.setData(myList);
        warehouseStockPieChart.setTitle("Warehouse Tea Stock Distribution");
    }
}