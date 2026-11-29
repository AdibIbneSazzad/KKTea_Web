package com.example.kktea_web.ayesha_2531729;

import com.example.kktea_web.HelloApplication;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class u6_sales_dashboardController {

    @javafx.fxml.FXML
    public void initialize() {
    }

    private void switchScene(ActionEvent actionEvent, String fxmlPath, String title) {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource(fxmlPath));
            Scene scene = new Scene(fxmlLoader.load());
            Stage stage = (Stage) ((Node) (actionEvent.getSource())).getScene().getWindow();
            stage.setTitle(title);
            stage.setScene(scene);
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @javafx.fxml.FXML
    public void openCreateDispatchDatesOA(ActionEvent actionEvent) {
        switchScene(actionEvent, "/com/example/kktea_web/ayesha_2531729/U6G1_CreateDispatchDatesView.fxml", "Create Dispatch Dates");
    }

    @javafx.fxml.FXML
    public void openAssignTransportCarrierOA(ActionEvent actionEvent) {
        switchScene(actionEvent, "/com/example/kktea_web/ayesha_2531729/U6G2_AssignTransportCarrierView.fxml", "Assign Transport Carrier");
    }

    @javafx.fxml.FXML
    public void openPostponeShipmentOA(ActionEvent actionEvent) {
        switchScene(actionEvent, "/com/example/kktea_web/ayesha_2531729/U6G3_PostponeShipmentDateView.fxml", "Postpone Shipment Date");
    }

    @javafx.fxml.FXML
    public void openWarehouseStockChartOA(ActionEvent actionEvent) {
        switchScene(actionEvent, "/com/example/kktea_web/ayesha_2531729/U6G4_WarehouseStockChartView.fxml", "Warehouse Stock Chart");
    }

    @javafx.fxml.FXML
    public void openWarehouseDampnessOA(ActionEvent actionEvent) {
        switchScene(actionEvent, "/com/example/kktea_web/ayesha_2531729/U6G5_CheckWarehouseDampnessView.fxml", "Check Warehouse Moisture");
    }

    @javafx.fxml.FXML
    public void openUpdateSalesLedgerOA(ActionEvent actionEvent) {
        switchScene(actionEvent, "/com/example/kktea_web/ayesha_2531729/U6G6_UpdateBuyerSalesLedgerView.fxml", "Update Buyer Sales Ledger");
    }

    @Deprecated
    public void openVerifyExportSealOA(ActionEvent actionEvent) {
        switchScene(actionEvent, "/com/example/kktea_web/ayesha_2531729/U6G7_CarrierDispatchChartView.fxml", "Carrier Dispatch Chart");
    }

    @javafx.fxml.FXML
    public void openAllocateAuctionSamplesOA(ActionEvent actionEvent) {
        switchScene(actionEvent, "/com/example/kktea_web/ayesha_2531729/U6G8_AllocateAuctionSamplesView.fxml", "Allocate Auction Sample Boxes");
    }

    @javafx.fxml.FXML
    public void logOutOA(ActionEvent actionEvent) {
        switchScene(actionEvent, "/com/example/kktea_web/ayesha_2531729/loginView.fxml", "KK Tea Estate - Login");
    }

    @javafx.fxml.FXML
    public void openApplyForLeaveOA(ActionEvent actionEvent) {
        switchScene(actionEvent,"/com/example/kktea_web/ayesha_2531729/U6G7_ApplyForLeaveView.fxml","Apply For Leave");
    }
}