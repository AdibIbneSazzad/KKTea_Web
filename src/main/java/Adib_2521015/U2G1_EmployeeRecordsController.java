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
import java.time.LocalDate;
import java.util.ArrayList;

public class U2G1_EmployeeRecordsController {

    @javafx.fxml.FXML
    private TableColumn<HrAndPayrollOfficer, String> DepartmanrCV;

    @javafx.fxml.FXML
    private TableView<HrAndPayrollOfficer> RecordTV;

    @javafx.fxml.FXML
    private TableColumn<HrAndPayrollOfficer, Double> salaryCV;

    @javafx.fxml.FXML
    private ComboBox<String> DepartmentCMB;

    @javafx.fxml.FXML
    private TableColumn<HrAndPayrollOfficer, String> Worker_TypeCV;

    @javafx.fxml.FXML
    private TableColumn<HrAndPayrollOfficer, LocalDate> Date_of_BirthCV;

    @javafx.fxml.FXML
    private TextField Date_of_BirthTF;

    @javafx.fxml.FXML
    private BorderPane dashboardBorderPane;

    @javafx.fxml.FXML
    private TextField NIDTF;

    @javafx.fxml.FXML
    private TableColumn<HrAndPayrollOfficer, String> Contact_NoCV;

    @javafx.fxml.FXML
    private TextField Contact_NoTF;

    @javafx.fxml.FXML
    private TextField Daily_Wage_Monthly_SalartTF;

    @javafx.fxml.FXML
    private TextField DesignationTF;

    @javafx.fxml.FXML
    private ComboBox<String> WorkerTypeCMB;

    @javafx.fxml.FXML
    private TableColumn<HrAndPayrollOfficer, String> NameCV;

    @javafx.fxml.FXML
    private TextField NameTF;

    @javafx.fxml.FXML
    private DatePicker JoiningDateDP;

    private ArrayList<HrAndPayrollOfficer> employeeList;

    @javafx.fxml.FXML
    public void initialize() {

        NameCV.setCellValueFactory(new PropertyValueFactory<>("Name"));
        Contact_NoCV.setCellValueFactory(new PropertyValueFactory<>("ContactNo"));
        DepartmanrCV.setCellValueFactory(new PropertyValueFactory<>("Department"));
        Worker_TypeCV.setCellValueFactory(new PropertyValueFactory<>("WorkerType"));
        Date_of_BirthCV.setCellValueFactory(new PropertyValueFactory<>("DateOfBirth"));
        salaryCV.setCellValueFactory(new PropertyValueFactory<>("MonthlySalary"));

        DepartmentCMB.getItems().addAll(
                "Production",
                "Factory",
                "Garden",
                "Office",
                "HR",
                "Accounts"
        );

        WorkerTypeCMB.getItems().addAll(
                "Permanent",
                "Temporary",
                "Daily Worker"
        );

        employeeList = new ArrayList<>();
    }

    @javafx.fxml.FXML
    public void SaveRecordBOA(ActionEvent actionEvent) {

        String name = NameTF.getText();
        String nid = NIDTF.getText();
        String contact = Contact_NoTF.getText();
        String workerType = WorkerTypeCMB.getValue();
        String department = DepartmentCMB.getValue();
        String designation = DesignationTF.getText();

        if (name.isEmpty() || nid.isEmpty() || contact.isEmpty()
                || workerType == null || department == null
                || designation.isEmpty() || Date_of_BirthTF.getText().isEmpty()
                || JoiningDateDP.getValue() == null
                || Daily_Wage_Monthly_SalartTF.getText().isEmpty()) {

            Alert a = new Alert(Alert.AlertType.ERROR);
            a.setContentText("Please fill in all required fields");
            a.showAndWait();
            return;
        }

        LocalDate dateOfBirth = LocalDate.parse(Date_of_BirthTF.getText());
        LocalDate joiningDate = JoiningDateDP.getValue();

        double wage = Double.parseDouble(Daily_Wage_Monthly_SalartTF.getText());

        double dailyWage = 0;
        double monthlySalary = 0;

        if (workerType.equals("Daily Worker")) {
            dailyWage = wage;
        } else {
            monthlySalary = wage;
        }

        HrAndPayrollOfficer h = new HrAndPayrollOfficer(
                name, nid, contact, workerType, department, designation,
                dateOfBirth, joiningDate, dailyWage, monthlySalary,
                null, null, null, null, null,
                null, null, null, null, null, null, 0
        );

        employeeList.add(h);

        Alert a = new Alert(Alert.AlertType.INFORMATION);
        a.setContentText("Employee record saved successfully");
        a.showAndWait();

        NameTF.clear();
        NIDTF.clear();
        Contact_NoTF.clear();
        Date_of_BirthTF.clear();
        DesignationTF.clear();
        Daily_Wage_Monthly_SalartTF.clear();
        DepartmentCMB.setValue(null);
        WorkerTypeCMB.setValue(null);
        JoiningDateDP.setValue(null);
    }

    @javafx.fxml.FXML
    public void ShowTableBOA(ActionEvent actionEvent) {

        RecordTV.getItems().clear();

        for (HrAndPayrollOfficer h : employeeList) {
            RecordTV.getItems().add(h);
        }
    }

    @javafx.fxml.FXML
    public void CalculateWagesBAO(ActionEvent actionEvent) {

        if (Daily_Wage_Monthly_SalartTF.getText().isEmpty()
                || WorkerTypeCMB.getValue() == null) {

            Alert a = new Alert(Alert.AlertType.ERROR);
            a.setContentText("Select worker type and enter wage or salary");
            a.showAndWait();
            return;
        }

        double wage = Double.parseDouble(Daily_Wage_Monthly_SalartTF.getText());

        if (WorkerTypeCMB.getValue().equals("Daily Worker")) {
            double monthlyWage = wage * 26;

            Alert a = new Alert(Alert.AlertType.INFORMATION);
            a.setContentText("Estimated Monthly Wage: " + monthlyWage);
            a.showAndWait();
        } else {
            Alert a = new Alert(Alert.AlertType.INFORMATION);
            a.setContentText("Monthly Salary: " + wage);
            a.showAndWait();
        }
    }

    @javafx.fxml.FXML
    public void BackToDashboardBOA(ActionEvent actionEvent) throws IOException {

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
    public void EmployeeRecordsBAO(ActionEvent actionEvent) throws IOException {

        FXMLLoader fxmlLoader = new FXMLLoader(
                getClass().getResource("/Adib_2521015/U2G1_EmployeeRecords.fxml")
        );

        dashboardBorderPane.setCenter(fxmlLoader.load());
    }

    @javafx.fxml.FXML
    public void AssignmentsBAO(ActionEvent actionEvent) throws IOException {

        FXMLLoader fxmlLoader = new FXMLLoader(
                getClass().getResource("/Adib_2521015/U2G4_EmployeeAssignments.fxml")
        );

        dashboardBorderPane.setCenter(fxmlLoader.load());
    }

    @javafx.fxml.FXML
    public void LeaveManagementBAO(ActionEvent actionEvent) throws IOException {

        FXMLLoader fxmlLoader = new FXMLLoader(
                getClass().getResource("/Adib_2521015/U2G3_LeaveRegister.fxml")
        );

        dashboardBorderPane.setCenter(fxmlLoader.load());
    }

    @javafx.fxml.FXML
    public void PayrollBAO(ActionEvent actionEvent) throws IOException {

        FXMLLoader fxmlLoader = new FXMLLoader(
                getClass().getResource("/Adib_2521015/U2G6_PayrollRuns.fxml")
        );

        dashboardBorderPane.setCenter(fxmlLoader.load());
    }

    @javafx.fxml.FXML
    public void AttendanceBAO(ActionEvent actionEvent) throws IOException {

        FXMLLoader fxmlLoader = new FXMLLoader(
                getClass().getResource("/Adib_2521015/U2G2_DailyAttendance.fxml")
        );

        dashboardBorderPane.setCenter(fxmlLoader.load());
    }

    @javafx.fxml.FXML
    public void HRReportsBAO(ActionEvent actionEvent) throws IOException {

        FXMLLoader fxmlLoader = new FXMLLoader(
                getClass().getResource("/Adib_2521015/U2G8_HRPayrollSummary.fxml")
        );

        dashboardBorderPane.setCenter(fxmlLoader.load());
    }

    @javafx.fxml.FXML
    public void WorkforceStatisticsBAO(ActionEvent actionEvent) throws IOException {

        FXMLLoader fxmlLoader = new FXMLLoader(
                getClass().getResource("/Adib_2521015/U2G7_WorkforceStatistics.fxml")
        );

        dashboardBorderPane.setCenter(fxmlLoader.load());
    }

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
}