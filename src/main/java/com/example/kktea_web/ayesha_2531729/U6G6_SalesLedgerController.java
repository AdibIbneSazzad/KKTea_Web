package com.example.kktea_web.ayesha_2531729;

import com.example.kktea_web.HelloApplication;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

public class U6G6_SalesLedgerController {

    @javafx.fxml.FXML
    private TextField boxesSoldTF;
    @javafx.fxml.FXML
    private TextField weightTF;
    @javafx.fxml.FXML
    private TextField revenueTF;
    @javafx.fxml.FXML
    private TableView<U6G6_SalesLedgerEntry> buyerSalesLedgerTable;
    @javafx.fxml.FXML
    private TableColumn<U6G6_SalesLedgerEntry, Integer> colBoxesSold;
    @javafx.fxml.FXML
    private TableColumn<U6G6_SalesLedgerEntry, Double> colWeight;
    @javafx.fxml.FXML
    private TableColumn<U6G6_SalesLedgerEntry, Double> colRevenue;

    private static final ObservableList<U6G6_SalesLedgerEntry> ledgerList = FXCollections.observableArrayList();

    @javafx.fxml.FXML
    public void initialize() {
        colBoxesSold.setCellValueFactory(new PropertyValueFactory<>("boxesSold"));
        colWeight.setCellValueFactory(new PropertyValueFactory<>("weight"));
        colRevenue.setCellValueFactory(new PropertyValueFactory<>("revenue"));

        buyerSalesLedgerTable.setItems(ledgerList);
    }

    @javafx.fxml.FXML
    public void showAddEntryOA(ActionEvent actionEvent) {
        String boxesText = boxesSoldTF.getText().trim();
        String weightText = weightTF.getText().trim();
        String revenueText = revenueTF.getText().trim();

        if (boxesText.isEmpty() || weightText.isEmpty() || revenueText.isEmpty()) {
            showAlert("Please fill in Boxes Sold, Total Weight, and Revenue.");
            return;
        }

        int boxesSold;
        double weight;
        double revenue;

        try {
            boxesSold = Integer.parseInt(boxesText);
            weight = Double.parseDouble(weightText);
            revenue = Double.parseDouble(revenueText);

            if (boxesSold <= 0 || weight <= 0 || revenue <= 0) {
                showAlert("All values must be greater than 0.");
                return;
            }
        } catch (NumberFormatException e) {
            showAlert("Please enter valid numbers for Boxes Sold, Weight, and Revenue.");
            return;
        }

        ledgerList.add(new U6G6_SalesLedgerEntry(boxesSold, weight, revenue));

        boxesSoldTF.clear();
        weightTF.clear();
        revenueTF.clear();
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