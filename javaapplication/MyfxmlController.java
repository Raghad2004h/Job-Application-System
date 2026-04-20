package javaapplication;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.net.URL;
import java.time.LocalDate;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.BorderPane;
import javafx.stage.FileChooser;

public class MyfxmlController implements Initializable {

    @FXML 
    private TextField nameIn;
    @FXML 
    private TextField addressIn;
    @FXML 
    private TextField phoneIn;

    @FXML 
    private ToggleGroup tg;

    @FXML 
    private DatePicker datePick;

    @FXML 
    private ImageView imgView;

    @FXML 
    private ListView<String> list1;
    @FXML 
    private ListView<String> list2;

    @FXML 
    private TextArea txtArea;

    @FXML 
    private Slider sizeSlide;

    @FXML 
    private ColorPicker colorPick;

    @FXML 
    private AnchorPane rootPane;
    @FXML
    private BorderPane rootBorder;

    private File selectedImageFile;

    // ================= IMAGE =================
    @FXML
    private void btnPhoto() {
        FileChooser fc = new FileChooser();
        fc.getExtensionFilters().add(
                new FileChooser.ExtensionFilter("Images", "*.png", "*.jpg", "*.jpeg")
        );

        File file = fc.showOpenDialog(null);

        if (file != null) {
            selectedImageFile = file;
            imgView.setImage(new Image(file.toURI().toString()));
        }
    }

    // ================= SKILLS =================
    @FXML
    private void toRight() {
        String s = list1.getSelectionModel().getSelectedItem();
        if (s != null) {
            list2.getItems().add(s);
            list1.getItems().remove(s);
        }
    }

    @FXML
    private void toLeft() {
        String s = list2.getSelectionModel().getSelectedItem();
        if (s != null) {
            list1.getItems().add(s);
            list2.getItems().remove(s);
        }
    }

    // ================= COVER LETTER =================
    @FXML
    private void btnLetter() {
        FileChooser fc = new FileChooser();
        File file = fc.showOpenDialog(null);

        if (file != null) {
            try (BufferedReader br = new BufferedReader(new FileReader(file))) {
                String line, text = "";
                while ((line = br.readLine()) != null) {
                    text += line + "\n";
                }
                txtArea.setText(text);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    // ================= SAVE =================
    @FXML
    private void saveBtn() {

        if (!validate()) return;

        try {
            String fileName = nameIn.getText() + "_" + (int)(Math.random() * 10000) + ".txt";
            FileWriter fw = new FileWriter(fileName);

            fw.write("Name: " + nameIn.getText() + "\n");
            fw.write("Address: " + addressIn.getText() + "\n");
            fw.write("Phone: " + phoneIn.getText() + "\n");

            RadioButton selected = (RadioButton) tg.getSelectedToggle();
            fw.write("Marital Status: " + (selected != null ? selected.getText() : "") + "\n");

            fw.write("Birthdate: " + datePick.getValue() + "\n");

            fw.write("Skills: " + list2.getItems() + "\n");

            fw.write("Cover Letter:\n" + txtArea.getText() + "\n");

            fw.write("Image: " + (selectedImageFile != null ? selectedImageFile.getName() : ""));

            fw.close();

            showAlert("Success", "Application saved successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ================= VALIDATION =================
    private boolean validate() {

        if (nameIn.getText().isEmpty()) return error("Name is required");
        if (addressIn.getText().isEmpty()) return error("Address is required");
        if (phoneIn.getText().isEmpty() || !phoneIn.getText().matches("\\d+"))
            return error("Valid phone required");

        if (tg.getSelectedToggle() == null)
            return error("Select marital status");

        if (datePick.getValue() == null)
            return error("Select birthdate");

        if (datePick.getValue().isAfter(LocalDate.of(2010, 1, 1)))
            return error("Birthdate must be before or equal 1/1/2010");

        if (list2.getItems().isEmpty())
            return error("Select at least one skill");

        if (txtArea.getText().isEmpty())
            return error("Cover letter required");

        if (selectedImageFile == null)
            return error("Upload image required");

        return true;
    }

    private boolean error(String msg) {
        showAlert("Error", msg);
        return false;
    }

    // ================= ALERT =================
    private void showAlert(String title, String msg) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setContentText(msg);
        alert.showAndWait();
    }

    // ================= MENU =================
    @FXML
    private void handleExit() {
        System.exit(0);
    }

    @FXML
    private void handleAbout() {
        showAlert("About",
                "Job Application System\n" +
                "Purpose: Manage job applications\n" +
                "Developer: Your Name");
    }

    // ================= INIT =================
    @Override
    public void initialize(URL url, ResourceBundle rb) {

        list1.getItems().addAll("Java", "HTML", "CSS", "JavaScript", "Python", "C++");

        sizeSlide.valueProperty().addListener((obs, oldV, newV) -> {
            txtArea.setStyle("-fx-font-size: " + newV.intValue() + "px;");
        });

        colorPick.setOnAction(e -> {

             String color ="#"+colorPick.getValue().toString().substring(2, 8);
             rootPane.setStyle("-fx-background-color:"+color+";");
            });
        
        // disable dates after 2010
        datePick.setDayCellFactory(picker -> new DateCell() {
            @Override
            public void updateItem(LocalDate date, boolean empty) {
                super.updateItem(date, empty);

                if (date.isAfter(LocalDate.of(2010, 1, 1))) {
                    setDisable(true);
                }
            }
        });
    }
}