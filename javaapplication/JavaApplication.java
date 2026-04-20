package javaapplication;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

/**
 * Raghad Haniya
 * 220221528
 */
public class JavaApplication extends Application{

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        launch(args);
     }

    @Override
    public void start(Stage stage) throws Exception {
        Parent p = FXMLLoader.load(getClass().getResource("Myfxml.fxml"));
        Scene s = new Scene(p);
        stage.setScene(s);
        stage.show();
    }
    
}
