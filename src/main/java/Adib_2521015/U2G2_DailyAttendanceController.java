package Adib_2521015;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

import java.io.IOException;
import java.time.LocalTime;
import java.util.ArrayList;

public class U2G2_DailyAttendanceController {

    @javafx.fxml.FXML
    private ComboBox<String> Corrected_Statusfxid;

    @javafx.fxml.FXML
    private TextField Worker_IDfxid;

    @javafx.fxml.FXML
    private AnchorPane MainAPfxid;

    @javafx.fxml.FXML
    private TableColumn<HrAndPayrollOfficer, String> Worker_IDfxidColumnfxid;

    @javafx.fxml.FXML
    private TableColumn<HrAndPayrollOfficer, LocalTime> Out_timefxidColumnfxid;

    @javafx.fxml.FXML
    private TableColumn<HrAndPayrollOfficer, String> Corrected_StatusfxidColumnfxid;

    @javafx.fxml.FXML
    private TextField Out_timefxid;

    @javafx.fxml.FXML
    private BorderPane dashboardBorderPane;

    @javafx.fxml.FXML
    private TextField In_timefxid;

    @javafx.fxml.FXML
    private TableColumn<HrAndPayrollOfficer, String> ReasonfxidColumnfxid;

    @javafx.fxml.FXML
    private TableColumn<HrAndPayrollOfficer, LocalTime> In_timefxidColumnfxid;

    @javafx.fxml.FXML
    private TableColumn<HrAndPayrollOfficer, String> ResultColumnfxid;

    @javafx.fxml.FXML
    private TableView<HrAndPayrollOfficer> RecordTablefxid;

    @javafx.fxml.FXML
    private ComboBox<String> Reasonfxid;

    private ArrayList<HrAndPayrollOfficer> attendanceList;

    @javafx.fxml.FXML
    public void initialize() {

        Worker_IDfxidColumnfxid.setCellValueFactory(
                new PropertyValueFactory<>("WorkerID"));

        Corrected_StatusfxidColumnfxid.setCellValueFactory(
                new PropertyValueFactory<>("CorrectedStatus"));

        In_timefxidColumnfxid.setCellValueFactory(
                new PropertyValueFactory<>("InTime"));

        Out_timefxidColumnfxid.setCellValueFactory(
                new PropertyValueFactory<>("OutTime"));

        ReasonfxidColumnfxid.setCellValueFactory(
                new PropertyValueFactory<>("AttendanceReason"));

        ResultColumnfxid.setCellValueFactory(
                new PropertyValueFactory<>("CorrectedStatus"));

        Corrected_Statusfxid.getItems().addAll(
                "Present",
                "Absent",
                "Late",
                "Half Day"
        );

        Reasonfxid.getItems().addAll(
                "Late Arrival",
                "Early Departure",
                "Forgot to Check In",
                "Forgot to Check Out",
                "Other"
        );

        attendanceList = new ArrayList<>();
    }

    @javafx.fxml.FXML
    public void BackToDashboard(ActionEvent actionEvent) throws IOException {

        FXMLLoader fxmlLoader = new FXMLLoader(
                getClass().getResource("/Adib_2521015/U2_Dashboard.fxml")
        );

        Scene scene = new Scene(fxmlLoader.load());

        Stage stage = (Stage) ((Node) actionEvent.getSource())
                .getScene().getWindow();

        stage.setScene(scene);
        stage.show();
    }

    @javafx.fxml.FXML
    public void SaveRecord(ActionEvent actionEvent) {

        String workerID = Worker_IDfxid.getText();
        String correctedStatus = Corrected_Statusfxid.getValue();
        String reason = Reasonfxid.getValue();
        String inTimeText = In_timefxid.getText();
        String outTimeText = Out_timefxid.getText();

        if (workerID.isEmpty() || correctedStatus == null
                || reason == null || inTimeText.isEmpty()
                || outTimeText.isEmpty()) {

            Alert a = new Alert(Alert.AlertType.ERROR);
            a.setContentText("Please fill in all required fields");
            a.showAndWait();
            return;
        }

        LocalTime inTime = LocalTime.parse(inTimeText);
        LocalTime outTime = LocalTime.parse(outTimeText);

        HrAndPayrollOfficer h = new HrAndPayrollOfficer(
                null, null, null, null, null, null,
                null, null, 0, 0,
                workerID, correctedStatus, reason, inTime, outTime,
                null, null, null, null, null, null, 0
        );

        attendanceList.add(h);

        Alert a = new Alert(Alert.AlertType.INFORMATION);
        a.setContentText("Attendance record saved successfully");
        a.showAndWait();

        Worker_IDfxid.clear();
        Corrected_Statusfxid.setValue(null);
        Reasonfxid.setValue(null);
        In_timefxid.clear();
        Out_timefxid.clear();
    }

    @javafx.fxml.FXML
    public void ShowTable(ActionEvent actionEvent) {

        RecordTablefxid.getItems().clear();

        for (HrAndPayrollOfficer h : attendanceList) {
            RecordTablefxid.getItems().add(h);
        }
    }
}