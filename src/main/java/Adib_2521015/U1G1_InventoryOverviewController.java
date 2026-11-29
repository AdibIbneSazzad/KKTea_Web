package Adib_2521015;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.event.ActionEvent;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.BorderPane;

import java.io.IOException;
import java.util.ArrayList;

public class U1G1_InventoryOverviewController {

    @FXML
    private BorderPane dashboardBorderPane;

    @FXML
    private TextField SystemQuantityTD;

    @FXML
    private TableView<InventoryAndProcurementOfficer> AdjustmentTV;

    @FXML
    private TableColumn<InventoryAndProcurementOfficer, String> ReasonCVV;

    @FXML
    private TableColumn<InventoryAndProcurementOfficer, String> ItemCV;

    @FXML
    private TextField ItemTF;

    @FXML
    private TableColumn<InventoryAndProcurementOfficer, String> ResultCV;

    @FXML
    private TableColumn<InventoryAndProcurementOfficer, Double> CountedCV;

    @FXML
    private TextArea RemarksTF;

    @FXML
    private TableColumn<InventoryAndProcurementOfficer, String> RemarksCV;

    @FXML
    private TextField CountedQuantityTD;

    @FXML
    private ComboBox<String> ReasonCMB;

    private ArrayList<InventoryAndProcurementOfficer> adjustmentList;

    @FXML
    public void initialize() {

        ItemCV.setCellValueFactory(
                new PropertyValueFactory<>("Item"));

        CountedCV.setCellValueFactory(
                new PropertyValueFactory<>("CountedQuantity"));

        ReasonCVV.setCellValueFactory(
                new PropertyValueFactory<>("AdjustmentReason"));

        RemarksCV.setCellValueFactory(
                new PropertyValueFactory<>("AdjustmentRemarks"));

        ResultCV.setCellValueFactory(
                new PropertyValueFactory<>("AdjustmentReason"));

        ReasonCMB.getItems().addAll(
                "Physical Count Difference",
                "Damaged Item",
                "Missing Item",
                "Other"
        );

        adjustmentList = new ArrayList<>();
    }

    // COMMON NAVIGATION METHOD
    private void openPage(String fileName) throws IOException {

        String path = "/Adib_2521015/" + fileName;

        java.net.URL url = getClass().getResource(path);

        if (url == null) {
            System.out.println("FXML file not found: " + path);
            return;
        }

        FXMLLoader loader = new FXMLLoader(url);

        dashboardBorderPane.setCenter(loader.load());
    }

    @FXML
    public void SaveAdjustmentBAO(ActionEvent actionEvent) {

        String item = ItemTF.getText();
        String reason = ReasonCMB.getValue();
        String remarks = RemarksTF.getText();

        if (item.isEmpty() || reason == null
                || CountedQuantityTD.getText().isEmpty()
                || SystemQuantityTD.getText().isEmpty()) {

            Alert a = new Alert(Alert.AlertType.ERROR);
            a.setContentText("Please fill in all required fields");
            a.showAndWait();
            return;
        }

        try {
            double countedQuantity =
                    Double.parseDouble(CountedQuantityTD.getText());

            double systemQuantity =
                    Double.parseDouble(SystemQuantityTD.getText());

            InventoryAndProcurementOfficer u =
                    new InventoryAndProcurementOfficer(
                            item,
                            reason,
                            remarks,
                            countedQuantity,
                            null, null, null, 0,
                            null, null, null
                    );

            adjustmentList.add(u);

            Alert a = new Alert(Alert.AlertType.INFORMATION);
            a.setContentText(
                    "Adjustment saved successfully. Difference: "
                            + (countedQuantity - systemQuantity)
            );
            a.showAndWait();

            ItemTF.clear();
            ReasonCMB.setValue(null);
            RemarksTF.clear();
            CountedQuantityTD.clear();
            SystemQuantityTD.clear();

        } catch (NumberFormatException e) {

            Alert a = new Alert(Alert.AlertType.ERROR);
            a.setContentText("Please enter valid quantities");
            a.showAndWait();
        }
    }

    @FXML
    public void ShowAdjustmentTableBAO(ActionEvent actionEvent) {

        AdjustmentTV.getItems().clear();

        for (InventoryAndProcurementOfficer u : adjustmentList) {
            AdjustmentTV.getItems().add(u);
        }
    }

    // NAVIGATION METHODS

    @FXML
    public void PurchaseRequestsBAO(ActionEvent actionEvent)
            throws IOException {
        openPage("User1G5View.fxml");
    }

    @FXML
    public void OrganicInputRegisterBAO(ActionEvent actionEvent)
            throws IOException {
        openPage("User1G2View.fxml");
    }

    @FXML
    public void MaterialStockBAO(ActionEvent actionEvent)
            throws IOException {
        openPage("User1G4View.fxml");
    }

    @FXML
    public void InventoryOverviewBAO(ActionEvent actionEvent)
            throws IOException {
        openPage("User1G1View.fxml");
    }

    @FXML
    public void IssueMaterialBAO(ActionEvent actionEvent)
            throws IOException {
        openPage("User1G4View.fxml");
    }

    @FXML
    public void SupplierListBAO(ActionEvent actionEvent)
            throws IOException {
        openPage("User1G6View.fxml");
    }

    @FXML
    public void OpenPurchaseOrdersBAO(ActionEvent actionEvent)
            throws IOException {
        openPage("User1G7View.fxml");
    }

    @FXML
    public void StockMovementBAO(ActionEvent actionEvent)
            throws IOException {
        openPage("User1G8View.fxml");
    }

    @FXML
    public void BackToDashboardBAO(ActionEvent actionEvent) {
        System.out.println("Dashboard FXML has not been specified.");
    }

    @FXML
    public void LogoutBAO(ActionEvent actionEvent) {
        System.out.println("Login FXML has not been specified.");
    }
}
