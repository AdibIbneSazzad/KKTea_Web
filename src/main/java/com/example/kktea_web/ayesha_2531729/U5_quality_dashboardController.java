package com.example.kktea_web.ayesha_2531729;

import com.example.kktea_web.HelloApplication;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.MenuBar;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

public class U5_quality_dashboardController {

    @javafx.fxml.FXML
    private MenuBar mainBorderPane;
    @javafx.fxml.FXML
    private BorderPane u5QualityDashboardBorderPane;
    @javafx.fxml.FXML
    private Label welcomeLabel;
    @javafx.fxml.FXML
    private AnchorPane labelForWelcome;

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
    public void openLeafQualityCheckOA(ActionEvent actionEvent) {
        switchScene(actionEvent, "/com/example/kktea_web/ayesha_2531729/U5G1_RecordIncomingLeafQualityCheckView.fxml", "Record Incoming Leaf Quality Check");
    }

    @javafx.fxml.FXML
    public void openSearchLotQualityOA(ActionEvent actionEvent) {
        switchScene(actionEvent, "/com/example/kktea_web/ayesha_2531729/U5G2_SearchLotQualityRecordsView.fxml", "Search Lot Quality Records");
    }

    @javafx.fxml.FXML
    public void openMoistureStandardOA(ActionEvent actionEvent) {
        switchScene(actionEvent, "/com/example/kktea_web/ayesha_2531729/U5G3_CheckMoistureStandardView.fxml", "Check Moisture Standard");
    }


    @javafx.fxml.FXML
    public void openHygieneAuditOA(ActionEvent actionEvent) {
        switchScene(actionEvent, "/com/example/kktea_web/ayesha_2531729/U5G5_ScheduleFactoryHygieneAuditView.fxml", "Schedule Factory Hygiene Audit");
    }

    @javafx.fxml.FXML
    public void openLotHoldStatusOA(ActionEvent actionEvent) {
        switchScene(actionEvent, "/com/example/kktea_web/ayesha_2531729/U5G6_SetLotHoldStatusView.fxml", "Set Lot Hold Status");
    }

    @javafx.fxml.FXML
    public void openRetestLotSwapOA(ActionEvent actionEvent) {
        switchScene(actionEvent, "/com/example/kktea_web/ayesha_2531729/U5G1_RecordIncomingLeafQualityCheckView.fxml", "Re-test Lot Swap");
    }

    @javafx.fxml.FXML
    public void LogOutOA(ActionEvent actionEvent) {
        switchScene(actionEvent, "/com/example/kktea_web/ayesha_2531729/loginView.fxml", "KK Tea Estate - Login");
    }

    @javafx.fxml.FXML
    public void openApplyForLeaveOA(ActionEvent actionEvent) {
        switchScene(actionEvent, "/com/example/kktea_web/ayesha_2531729/U5G4_ApplyForLeave.fxml", "Apply for Leave");
    }

    @javafx.fxml.FXML
    public void openQualityGradeChartOA(ActionEvent actionEvent) {
        switchScene(actionEvent, "/com/example/kktea_web/ayesha_2531729/U5G7_QualityGradeChartView.fxml", "Quality Grade Chart ");
    }
}