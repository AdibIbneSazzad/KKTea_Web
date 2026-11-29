package com.example.kktea_web.ayesha_2531729;

import com.example.kktea_web.HelloApplication;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.DatePicker;
import javafx.stage.Stage;

import java.io.*;
import java.time.LocalDate;
import java.util.ArrayList;

public class U5G8_DownloadQCReportController
{
    @javafx.fxml.FXML
    private DatePicker reportStartDateDP;

    @javafx.fxml.FXML
    public void initialize() {
    }

    private Employee currentOfficer;
    public void setOfficer(Employee officer) { this.currentOfficer = officer; }

    @javafx.fxml.FXML
    public void downloadTxtReportOA(ActionEvent actionEvent) {
        LocalDate fromDate = reportStartDateDP.getValue();
        ArrayList<U5G1_LeafQualityCheck> records = loadBin("u5g1_leaf_quality.bin");

        try (PrintWriter writer = new PrintWriter(new FileWriter("u5g8_qc_summary_report.txt"))) {
            writer.println("KK TEA ESTATE - QUALITY COMPLIANCE REPORT");
            writer.println("Filter From Date: " + (fromDate != null ? fromDate : "All Dates"));
            writer.println("-------------------------------------------------------------------");
            int count = 0;
            for (U5G1_LeafQualityCheck r : records) {
                if (fromDate == null || !r.getCheckDate().isBefore(fromDate)) {
                    writer.println(r.toTextReportLine());
                    count++;
                }
            }
            writer.println("-------------------------------------------------------------------");
            writer.println("Total Records Exported: " + count);
            showAlert(Alert.AlertType.INFORMATION, "Export Complete", "Saved " + count + " records to u5g8_qc_summary_report.txt");
        } catch (IOException e) {
            showAlert(Alert.AlertType.ERROR, "Export Error", e.getMessage());
        }

    }

    @javafx.fxml.FXML
    public void backToDashboardOA(ActionEvent actionEvent) {
        try{
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("/com/example/kktea_web/ayesha_2531729/u5_quality_dashboard_view.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        Stage stage = (Stage)((Node)(actionEvent.getSource())).getScene().getWindow();
        stage.setTitle("Hello!");
        stage.setScene(scene);
        stage.show();
    }catch (Exception e){
        //
    }
    }
    @SuppressWarnings("unchecked")
    private <T> ArrayList<T> loadBin(String filename) {
        File f = new File(filename);
        if (!f.exists()) return new ArrayList<>();
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(f))) {
            return (ArrayList<T>) in.readObject();
        } catch (Exception e) { return new ArrayList<>(); }
    }

    private void showAlert(Alert.AlertType type, String title, String msg) {
        Alert a = new Alert(type); a.setTitle(title); a.setHeaderText(null); a.setContentText(msg); a.showAndWait();
    }
}