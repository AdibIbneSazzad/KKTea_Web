package Adib_2521015;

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

public class U1G2_LowStockAlertsController {

    @javafx.fxml.FXML
    private BorderPane dashboardBorderPane;

    @javafx.fxml.FXML
    private TextField Requested_QuantityTF;

    @javafx.fxml.FXML
    private TableView<InventoryAndProcurementOfficer> RecordTV;

    @javafx.fxml.FXML
    private TableColumn<InventoryAndProcurementOfficer, String> ItemCV;

    @javafx.fxml.FXML
    private TableColumn<InventoryAndProcurementOfficer, Double> Requested_QuantityCV;

    @javafx.fxml.FXML
    private TextField ItemTF;

    @javafx.fxml.FXML
    private TableColumn<InventoryAndProcurementOfficer, String> ResultCV;

    @javafx.fxml.FXML
    private TableColumn<InventoryAndProcurementOfficer, String> UnitCV;

    @javafx.fxml.FXML
    private TextField UnitTF;

    @javafx.fxml.FXML
    private TextField RemarksTF;

    @javafx.fxml.FXML
    private TableColumn<InventoryAndProcurementOfficer, String> RemarksCV;

    private ArrayList<InventoryAndProcurementOfficer> lowStockList;

    @javafx.fxml.FXML
    public void initialize() {

        ItemCV.setCellValueFactory(new PropertyValueFactory<>("LowStockItem"));
        Requested_QuantityCV.setCellValueFactory(new PropertyValueFactory<>("RequestedQuantity"));
        UnitCV.setCellValueFactory(new PropertyValueFactory<>("Unit"));
        RemarksCV.setCellValueFactory(new PropertyValueFactory<>("LowStockRemarks"));
        ResultCV.setCellValueFactory(new PropertyValueFactory<>("LowStockRemarks"));

        lowStockList = new ArrayList<>();
    }

    @javafx.fxml.FXML
    public void BackToDashboard(ActionEvent actionEvent) throws IOException {

        FXMLLoader fxmlLoader = new FXMLLoader(
                getClass().getResource("/Adib_2521015/U1_Dashboard.fxml")
        );

        Scene scene = new Scene(fxmlLoader.load());

        Stage stage = (Stage) ((Node) actionEvent.getSource())
                .getScene().getWindow();

        stage.setScene(scene);
        stage.show();
    }

    @javafx.fxml.FXML
    public void SaveRecordBOA(ActionEvent actionEvent) {

        String item = ItemTF.getText();
        String unit = UnitTF.getText();
        String remarks = RemarksTF.getText();
        double requestedQuantity = Double.parseDouble(Requested_QuantityTF.getText());

        if (item.isEmpty() || unit.isEmpty() || Requested_QuantityTF.getText().isEmpty()) {

            Alert a = new Alert(Alert.AlertType.ERROR);
            a.setContentText("Please fill in the required fields");
            a.showAndWait();
            return;
        }

        InventoryAndProcurementOfficer u = new InventoryAndProcurementOfficer(
                null, null, null, 0,
                item, unit, remarks, requestedQuantity,
                null, null, null
        );

        lowStockList.add(u);

        Alert a = new Alert(Alert.AlertType.INFORMATION);
        a.setContentText("Record saved successfully");
        a.showAndWait();

        ItemTF.clear();
        UnitTF.clear();
        Requested_QuantityTF.clear();
        RemarksTF.clear();
    }

    @javafx.fxml.FXML
    public void ShowTableBOA(ActionEvent actionEvent) {

        RecordTV.getItems().clear();

        for (InventoryAndProcurementOfficer u : lowStockList) {
            RecordTV.getItems().add(u);
        }
    }
}