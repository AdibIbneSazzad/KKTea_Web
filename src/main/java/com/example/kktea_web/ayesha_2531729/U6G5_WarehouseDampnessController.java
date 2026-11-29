package com.example.kktea_web.ayesha_2531729;

import com.example.kktea_web.HelloApplication;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.stage.Stage;

public class U6G5_WarehouseDampnessController {

    @javafx.fxml.FXML
    private ComboBox<String> warehouseLocationComboBox;
    @javafx.fxml.FXML
    private Label warehouseDampnessPercentageLabel;

    @javafx.fxml.FXML
    public void initialize() {
        warehouseLocationComboBox.getItems().addAll(
                "Warehouse A - Panchagarh Main",
                "Warehouse B - Tetulia Dispatch Hub",
                "Warehouse C - Chittagong Port Storage",
                "Warehouse D - Dhaka Central Depot"
        );
    }

    @javafx.fxml.FXML
    public void handleCheckWarehouseDampness(ActionEvent actionEvent) {
        String location = warehouseLocationComboBox.getValue();

        if (location == null || location.isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setHeaderText(null);
            alert.setContentText("Please select a Warehouse Location first.");
            alert.showAndWait();
            return;
        }

        if (location.startsWith("Warehouse A")) {
            warehouseDampnessPercentageLabel.setText("11.5% (Optimal - Safe)");
        } else if (location.startsWith("Warehouse B")) {
            warehouseDampnessPercentageLabel.setText("12.8% (Optimal - Safe)");
        } else if (location.startsWith("Warehouse C")) {
            warehouseDampnessPercentageLabel.setText("15.4% (High - Dehumidify)");
        } else {
            warehouseDampnessPercentageLabel.setText("12.0% (Optimal - Safe)");
        }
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
}