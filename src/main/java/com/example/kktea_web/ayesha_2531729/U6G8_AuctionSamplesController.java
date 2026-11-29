package com.example.kktea_web.ayesha_2531729;

import com.example.kktea_web.HelloApplication;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

public class U6G8_AuctionSamplesController {

    @javafx.fxml.FXML
    private TableColumn<U6G8_AuctionSample, Integer> colQuantity;
    @javafx.fxml.FXML
    private TableView<U6G8_AuctionSample> allocateAuctionTable;
    @javafx.fxml.FXML
    private ComboBox<String> buyerBrokerCardComboBox;
    @javafx.fxml.FXML
    private TableColumn<U6G8_AuctionSample, String> colBuyerCard;
    @javafx.fxml.FXML
    private TextField sampleQuantityTF;

    private static final ObservableList<U6G8_AuctionSample> sampleList = FXCollections.observableArrayList();

    @javafx.fxml.FXML
    public void initialize() {
        colBuyerCard.setCellValueFactory(new PropertyValueFactory<>("buyerCard"));
        colQuantity.setCellValueFactory(new PropertyValueFactory<>("quantity"));

        buyerBrokerCardComboBox.getItems().addAll(
                "National Brokers Ltd (NB-101)",
                "Purbo Bangla Brokers (PB-204)",
                "Unity Tea Brokers (UT-309)",
                "Ispahani Tea Auctions (IT-412)"
        );

        allocateAuctionTable.setItems(sampleList);
    }

    @javafx.fxml.FXML
    public void showAllocateOA(ActionEvent actionEvent) {
        String buyerCard = buyerBrokerCardComboBox.getValue();
        String qtyText = sampleQuantityTF.getText().trim();

        if (buyerCard == null || buyerCard.isEmpty() || qtyText.isEmpty()) {
            showAlert("Please select a Buyer/Broker Card and enter sample quantity.");
            return;
        }

        int quantity;
        try {
            quantity = Integer.parseInt(qtyText);
            if (quantity <= 0) {
                showAlert("Sample quantity must be greater than 0.");
                return;
            }
        } catch (NumberFormatException e) {
            showAlert("Sample quantity must be a valid whole number.");
            return;
        }

        sampleList.add(new U6G8_AuctionSample(buyerCard, quantity));

        buyerBrokerCardComboBox.setValue(null);
        sampleQuantityTF.clear();
    }

    @javafx.fxml.FXML
    public void backToDashboardOA(ActionEvent actionEvent) {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("/com/example/kktea_web/ayesha_2531729/u6_sales_dashboard_view.fxml"));
            Scene scene = new Scene(fxmlLoader.load());
            Stage stage = (Stage) ((Node) (actionEvent.getSource())).getScene().getWindow();
            stage.setTitle("Sales & Dispatch Officer Dashboard");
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