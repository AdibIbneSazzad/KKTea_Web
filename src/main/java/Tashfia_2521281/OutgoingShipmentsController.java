package Tashfia_2521281;

import com.example.kktea_web.AppendableObjectOutputStream;
import javafx.scene.control.Alert;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.event.ActionEvent;
import javafx.scene.control.cell.PropertyValueFactory;

import java.io.*;
import java.time.LocalDate;

public class OutgoingShipmentsController
{
    @javafx.fxml.FXML
    private TableView dispatchedShipmentsTV;
    @javafx.fxml.FXML
    private TableColumn<OutgoingShipment, Integer> shipmentIdTC;
    @javafx.fxml.FXML
    private TableColumn dispatchDateTC;
    @javafx.fxml.FXML
    private TextField remarksTF;
    @javafx.fxml.FXML
    private TableColumn newStatusTC;
    @javafx.fxml.FXML
    private TableColumn remarksTC;
    @javafx.fxml.FXML
    private TextField newStatusTF;
    @javafx.fxml.FXML
    private TextField statusIdTF;
    @javafx.fxml.FXML
    private TextField dispatchDateTF;

    @javafx.fxml.FXML
    public void initialize() {
        shipmentIdTC.setCellValueFactory(new PropertyValueFactory<>("ShipmentID"));
        newStatusTC.setCellValueFactory(new PropertyValueFactory<>("NewStatus"));
        remarksTC.setCellValueFactory(new PropertyValueFactory<>("newStatus"));
        dispatchDateTC.setCellValueFactory(new PropertyValueFactory<>("Dispatchdate"));

    }

    @javafx.fxml.FXML
    public void showTableOA(ActionEvent actionEvent) {
        dispatchedShipmentsTV.getItems().clear();
        try {
            File file = new File("OutgoingShipments.bin");
            if (file.exists()) {
                FileInputStream fis = new FileInputStream(file);
                ObjectInputStream ois = new ObjectInputStream(fis);

                while(true) {
                    try{
                        OutgoingShipment l = (OutgoingShipment) ois.readObject();
                        dispatchedShipmentsTV.getItems().addAll(new OutgoingShipment[]{});
                    } catch (EOFException e){
                        ois.close();
                        System.out.println("File Done Reading");
                    }

                }
            } else {
                Alert alert = new Alert(Alert.AlertType.INFORMATION);
                alert.setTitle("Alrt");
                alert.setContentText("No Dispatchment yet");
            }
        } catch (Exception e) {
            System.out.println("Some error happened");
        }
    }

    @javafx.fxml.FXML
    public void shipmentTrackingButtonOA(ActionEvent actionEvent) {
    try{

        OutgoingShipment OutS = new OutgoingShipment(Integer.parseInt(statusIdTF.getText()),
                newStatusTF.getText(), remarksTF.getText(), dispatchDateTF.getText());
        statusIdTF.clear();
        newStatusTF.clear();
        remarksTF.clear();
        dispatchDateTF.clear();

        File f = new File("OutgoingShipments.bin");
        FileOutputStream fos = null;
        ObjectOutputStream oos = null;
        if (f.exists()) {
            fos = new FileOutputStream(f, true);
            oos = new AppendableObjectOutputStream(fos);
            oos.writeObject(OutS);
            oos.close();
        } else {
            fos = new FileOutputStream(f, true);
            oos = new ObjectOutputStream(fos);
            oos.writeObject(OutS);
            oos.close();
        }
    } catch (Exception e) {
    System.out.println("Error found");
}
    }
}