package com.example.kktea_web.ayesha_2531729;

import com.example.kktea_web.HelloApplication;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.CheckBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

import java.util.ArrayList;

public class U5G6_LotHoldStatusController {

    @javafx.fxml.FXML
    private CheckBox onHoldCheckBox;
    @javafx.fxml.FXML
    private TableColumn<U5G6_LotHoldStatus, Boolean> colApprovedStatus;
    @javafx.fxml.FXML
    private TableColumn<U5G6_LotHoldStatus, Boolean> colOnHoldStatus;
    @javafx.fxml.FXML
    private CheckBox approvedCheckbox;
    @javafx.fxml.FXML
    private TableColumn<U5G6_LotHoldStatus, String> colLotId;
    @javafx.fxml.FXML
    private TableView<U5G6_LotHoldStatus> lotStatusTable;
    @javafx.fxml.FXML
    private TextField lotIdTF;

    // private static final String BIN_FILE = "u5g6_lot_status.bin";
    private ArrayList<U5G6_LotHoldStatus> statusList = new ArrayList<>();
    private Employee currentOfficer;

    public void setOfficer(Employee officer) {
        this.currentOfficer = officer;
    }

    @javafx.fxml.FXML
    public void initialize() {
        colLotId.setCellValueFactory(new PropertyValueFactory<>("lotId"));
        colApprovedStatus.setCellValueFactory(new PropertyValueFactory<>("approved"));
        colOnHoldStatus.setCellValueFactory(new PropertyValueFactory<>("onHold"));
        // statusList = loadBin(BIN_FILE);
        lotStatusTable.getItems().setAll(statusList);
    }

    @javafx.fxml.FXML
    public void backToDashboardOA(ActionEvent actionEvent) {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("/com/example/kktea_web/ayesha_2531729/u5_quality_dashboard_view.fxml"));
            Scene scene = new Scene(fxmlLoader.load());
            Stage stage = (Stage) ((Node) (actionEvent.getSource())).getScene().getWindow();
            stage.setTitle("Hello!");
            stage.setScene(scene);
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @javafx.fxml.FXML
    public void addLotStatusOA(ActionEvent actionEvent) {
    }
}