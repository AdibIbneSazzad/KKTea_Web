package com.example.kktea_web.Adib_2521015;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.ArrayList;

public class U1G1_InventoryOverviewController {
    @javafx.fxml.FXML
    private BorderPane dashboardBorderPane;
    @javafx.fxml.FXML
    private TextField SystemQuantityTD;
    @javafx.fxml.FXML
    private TableView<InventoryAndProcurementOfficer> AdjustmentTV;
    @javafx.fxml.FXML
    private TableColumn<InventoryAndProcurementOfficer, String> ReasonCVV;
    @javafx.fxml.FXML
    private TableColumn<InventoryAndProcurementOfficer, String> ItemCV;
    @javafx.fxml.FXML
    private TextField ItemTF;
    @javafx.fxml.FXML
    private TableColumn<InventoryAndProcurementOfficer, String> ResultCV;
    @javafx.fxml.FXML
    private TableColumn<InventoryAndProcurementOfficer, Double> CountedCV;
    @javafx.fxml.FXML
    private TextArea RemarksTF;
    @javafx.fxml.FXML
    private TableColumn<InventoryAndProcurementOfficer, String> RemarksCV;
    @javafx.fxml.FXML
    private TextField CountedQuantityTD;
    @javafx.fxml.FXML
    private ComboBox<String> ReasonCMB;

    private ArrayList<InventoryAndProcurementOfficer> adjustmentList;

    @javafx.fxml.FXML
    public void initialize() {

        ItemCV.setCellValueFactory(new PropertyValueFactory<>("item"));
        CountedCV.setCellValueFactory(new PropertyValueFactory<>("countedQuantity"));
        ReasonCVV.setCellValueFactory(new PropertyValueFactory<>("adjustmentReason"));
        RemarksCV.setCellValueFactory(new PropertyValueFactory<>("adjustmentRemarks"));
        ResultCV.setCellValueFactory(new PropertyValueFactory<>("adjustmentReason"));
        ReasonCMB.getItems().addAll("Physical Count Difference", "Damaged Item", "Missing Item", "Other");

        adjustmentList = new ArrayList<>();
    }


    @javafx.fxml.FXML
    public void SaveAdjustmentBAO(ActionEvent actionEvent) {

        String item = ItemTF.getText();
        String reason = ReasonCMB.getValue();
        String remarks = RemarksTF.getText();

        if (item.isEmpty()
                || reason == null
                || CountedQuantityTD.getText().isEmpty()
                || SystemQuantityTD.getText().isEmpty()) {

            Alert a = new Alert(Alert.AlertType.ERROR);
            a.setTitle("Input Error");
            a.setHeaderText(null);
            a.setContentText("Please fill in all required fields.");
            a.showAndWait();

            return;
        }

        try {
            double countedQuantity = Double.parseDouble(CountedQuantityTD.getText());
            double systemQuantity = Double.parseDouble(SystemQuantityTD.getText());

            if (countedQuantity < 0 || systemQuantity < 0) {
                Alert a = new Alert(Alert.AlertType.ERROR);
                a.setTitle("Input Error");
                a.setHeaderText(null);
                a.setContentText("Quantities cannot be negative.");
                a.showAndWait();
                return;
            }

            InventoryAndProcurementOfficer u = new InventoryAndProcurementOfficer(
                            item,
                            reason,
                            remarks,
                            countedQuantity,
                            null,
                            null,
                            null,
                            0,
                            null,
                            null,
                            null);


            adjustmentList.add(u);

            Alert a = new Alert(Alert.AlertType.INFORMATION);
            a.setTitle("Success");
            a.setHeaderText(null);
            a.setContentText("Adjustment saved successfully.");
            a.showAndWait();

            ItemTF.clear();
            CountedQuantityTD.clear();
            SystemQuantityTD.clear();
            RemarksTF.clear();
            ReasonCMB.setValue(null);

        }
        catch (NumberFormatException e) {

            Alert a = new Alert(Alert.AlertType.ERROR);
            a.setTitle("Input Error");
            a.setHeaderText(null);
            a.setContentText("Please enter valid numeric quantities.");
            a.showAndWait();
        }
    }


    @javafx.fxml.FXML
    public void ShowAdjustmentTableBAO(ActionEvent actionEvent) {
        AdjustmentTV.getItems().clear();
        for (InventoryAndProcurementOfficer u : adjustmentList) {
            AdjustmentTV.getItems().add(u);
        }
    }


    @javafx.fxml.FXML
    public void BackToDashboardBAO(ActionEvent actionEvent) throws IOException {

        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/Adib_2521015/U1_Dashboard.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        Stage stage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
        stage.setScene(scene);
        stage.show();
    }

    // Purchase Requests
    @javafx.fxml.FXML
    public void PurchaseRequestsBAO(ActionEvent actionEvent) throws IOException {

        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/Adib_2521015/U1G5_PurchaseRequest.fxml"));
        dashboardBorderPane.setCenter(fxmlLoader.load());
    }

    // Organic Input Register
    @javafx.fxml.FXML
    public void OrganicInputRegisterBAO(ActionEvent actionEvent) throws IOException {

        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/Adib_2521015/U1G2_LowStockRequest.fxml"));
        dashboardBorderPane.setCenter(fxmlLoader.load());
    }

    // Logout
    @javafx.fxml.FXML
    public void LogoutBAO(ActionEvent actionEvent) throws IOException {

        FXMLLoader fxmlLoader = new FXMLLoader(
                getClass().getResource("/Adib_2521015/Login.fxml")
        );

        Scene scene = new Scene(fxmlLoader.load());

        Stage stage = (Stage) ((Node) actionEvent.getSource())
                .getScene().getWindow();

        stage.setScene(scene);
        stage.show();
    }

    // Material Stock
    @javafx.fxml.FXML
    public void MaterialStockBAO(ActionEvent actionEvent) throws IOException {

        FXMLLoader fxmlLoader = new FXMLLoader(
                getClass().getResource(
                        "/Adib_2521015/U1G3_MaterialStock.fxml"
                )
        );

        dashboardBorderPane.setCenter(fxmlLoader.load());
    }

    // Inventory Overview
    @javafx.fxml.FXML
    public void InventoryOverviewBAO(ActionEvent actionEvent) throws IOException {

        FXMLLoader fxmlLoader = new FXMLLoader(
                getClass().getResource(
                        "/Adib_2521015/U1G1_InventoryOverview.fxml"
                )
        );

        dashboardBorderPane.setCenter(fxmlLoader.load());
    }

    // Issue Material
    @javafx.fxml.FXML
    public void IssueMaterialBAO(ActionEvent actionEvent) throws IOException {

        FXMLLoader fxmlLoader = new FXMLLoader(
                getClass().getResource(
                        "/Adib_2521015/U1G4_IssueMaterial.fxml"
                )
        );

        dashboardBorderPane.setCenter(fxmlLoader.load());
    }

    // Supplier List
    @javafx.fxml.FXML
    public void SupplierListBAO(ActionEvent actionEvent) throws IOException {

        FXMLLoader fxmlLoader = new FXMLLoader(
                getClass().getResource(
                        "/Adib_2521015/U1G6_SupplierList.fxml"
                )
        );

        dashboardBorderPane.setCenter(fxmlLoader.load());
    }

    // Open Purchase Orders
    @javafx.fxml.FXML
    public void OpenPurchaseOrdersBAO(ActionEvent actionEvent) throws IOException {

        FXMLLoader fxmlLoader = new FXMLLoader(
                getClass().getResource(
                        "/Adib_2521015/U1G7_PurchaseOrders.fxml"
                )
        );

        dashboardBorderPane.setCenter(fxmlLoader.load());
    }

    // Stock Movement
    @javafx.fxml.FXML
    public void StockMovementBAO(ActionEvent actionEvent) throws IOException {

        FXMLLoader fxmlLoader = new FXMLLoader(
                getClass().getResource(
                        "/Adib_2521015/U1G8_StockMovement.fxml"
                )
        );

        dashboardBorderPane.setCenter(fxmlLoader.load());
    }
}