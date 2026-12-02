package Tashfia_2521281;



import com.example.kktea_web.AppendableObjectOutputStream;
import javafx.event.ActionEvent;
import javafx.scene.control.Alert;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.text.Text;

import java.io.*;

public class IncomingLeafLotsController
{
    @javafx.fxml.FXML
    private TableColumn<LeafLots, Integer> collectedWeightTC;
    @javafx.fxml.FXML
    private TextField collectedWeightTF;
    @javafx.fxml.FXML
    private TableColumn<LeafLots, Integer> receivedWeightTC;
    @javafx.fxml.FXML
    private TextField receivedWeightTF;
    @javafx.fxml.FXML
    private TableView<LeafLots> receiveLeafTB;
    @javafx.fxml.FXML
    private TableColumn<LeafLots, Integer> incomingLeafLotsTC;
    @javafx.fxml.FXML
    private TableColumn<LeafLots, String> receivingTimeTC;
    @javafx.fxml.FXML
    private TextField incomingLeafLotsTF;
    @javafx.fxml.FXML
    private TextField receivingTimeTF;
    @javafx.fxml.FXML
    private Text inc;

    @javafx.fxml.FXML
    public void initialize() {
        incomingLeafLotsTC.setCellValueFactory(new PropertyValueFactory<>("IncomingLeafLots"));
        collectedWeightTC.setCellValueFactory(new PropertyValueFactory<>("CollectedWeight"));
        receivedWeightTC.setCellValueFactory(new PropertyValueFactory<>("ReceievedWeight"));
        receivingTimeTC.setCellValueFactory(new PropertyValueFactory<>("ReceievingTime"));
    }

    @javafx.fxml.FXML
    public void processLossOA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void saveOA(ActionEvent actionEvent) {
        try {
            LeafLots lf = new LeafLots(Integer.parseInt(incomingLeafLotsTF.getText()),
                    Integer.parseInt(collectedWeightTF.getText()), Integer.parseInt(receivedWeightTF.getText()), receivingTimeTF.getText());
            incomingLeafLotsTF.clear();
            collectedWeightTF.clear();
            receivedWeightTF.clear();
            receivingTimeTF.clear();

            File f = new File("IncomingLeafLots.bin");
            FileOutputStream fos = null;
            ObjectOutputStream oos = null;
            if (f.exists()) {
                fos = new FileOutputStream(f, true);
                oos = new AppendableObjectOutputStream(fos);
                oos.writeObject(lf);
                oos.close();
            } else {
                fos = new FileOutputStream(f, true);
                oos = new ObjectOutputStream(fos);
                oos.writeObject(lf);
                oos.close();
            }
        } catch (Exception e) {
            System.out.println("Error found");
        }
    }

    @javafx.fxml.FXML
    public void productionIssuesOA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void processStagesOA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void productionBatchesOA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void gradesAndQuantityOA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void receiveLeafOA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void loadOA(ActionEvent actionEvent) {
        receiveLeafTB.getItems().clear();
        try {
            File file = new File("IncomingLeafLots.bin");
            if (file.exists()) {
                FileInputStream fis = new FileInputStream(file);
                ObjectInputStream ois = new ObjectInputStream(fis);

                while(true) {
                    try{
                        LeafLots l = (LeafLots) ois.readObject();
                        receiveLeafTB.getItems().addAll(new LeafLots[]{l});
                    } catch (EOFException e){
                        ois.close();
                        System.out.println("File Done Reading");
                    }

                }
            } else {
                Alert alert = new Alert(Alert.AlertType.INFORMATION);
                alert.setTitle("Alrt");
                alert.setContentText("No Refugee Created yet");
            }
        } catch (Exception e) {
            System.out.println("Some error happened");
        }
    }

    @javafx.fxml.FXML
    public void productionReportsOA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void productionTargetOA(ActionEvent actionEvent) {
    }
}