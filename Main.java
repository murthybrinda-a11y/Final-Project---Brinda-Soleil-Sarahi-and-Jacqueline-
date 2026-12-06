import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Main extends Application 
{
    @Override
    public void start(Stage stage)
    {
        ClientDevice client = new ClientDevice();
        EncryptionMethod encryption = new EncryptionMethod("Password@1234");
        VirtualTunnel tunnel = new VirtualTunnel(encryption);
        VpnConnections vpnConnections = new VpnConnections(tunnel);
        TrafficLogger trafficLogger = new TrafficLogger();
        VpnServer vpnServer = new VpnServer("Japan", "198.51.100.42", 80);

        Vpnsimulationcontroller controller = new Vpnsimulationcontroller(
                client, vpnConnections, trafficLogger, vpnServer);

        Scene scene = new Scene(controller.getMain(), 900, 620);
        stage.setTitle("VPN Simulation");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args)
    {
        launch(args);
    }
}