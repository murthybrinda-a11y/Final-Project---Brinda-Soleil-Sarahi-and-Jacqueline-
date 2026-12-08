import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;


public class Main extends Application
{
   public static void main(String [] args)
   {
        launch(args);
   }

   @Override
   public void start(Stage primaryStage)
   {
    primaryStage.setTitle("VPN Simulation");
    primaryStage.setHeight(1000);
    primaryStage.setWidth(1000);
    primaryStage.setResizable(false);

//get the controller//get the trafficvis

    Vpnsimulationcontroller controller = new Vpnsimulationcontroller();
    Scene scene = new Scene(controller.getView());
    primaryStage.setScene(scene);
    primaryStage.show();

   }
}
