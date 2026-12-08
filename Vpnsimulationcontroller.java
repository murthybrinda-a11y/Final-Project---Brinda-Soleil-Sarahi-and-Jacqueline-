import javafx.geometry.Insets;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
public class  Vpnsimulationcontroller
{
    //connections to other classes with objects
    private final ClientDevice client = new ClientDevice("73.142.18.55");
    private final TrafficLogger logger = new TrafficLogger();
    private final TrafficVisualizer visualizer = new TrafficVisualizer();
    private final VpnConnections vpn = new VpnConnections(new VirtualTunnel(new EncryptionMethod("vpnsecret")));


    //screen parts
    private final VBox root = new VBox(15);
    private final TextField messageBox = new TextField();
    private final Button sendButton = new Button("Send Message");
    private final Button vpnButton = new Button("Turn VPN on");
    //This is a dropdown that holds Vpnserver objects when the user picks a contry, we get that server's IP and pass it to VpnConnections
    private final ComboBox<VpnServer> serverDropdown = new ComboBox<>();
    private final Label statusPill = new Label();
    private final Label warningLabel = new Label();

    //text inside the 4 boxes
    private final Label youSentText = makeBoxText("Nothing sent yet.");
    private final TextArea loggerArea = new TextArea();
    private final Label hackerText = makeBoxText("Waiting for traffic...");
    private final Label serverText = makeBoxText("VPN is off.");

    public Vpnsimulationcontroller()
    {
        VpnServer usa = new VpnServer("United States", 40);
        VpnServer germany = new VpnServer("Germany", 110);
        VpnServer brazil = new VpnServer("Brazil", 150);
        VpnServer japan = new VpnServer("Japan", 180);

        serverDropdown.getItems().add(usa);
        serverDropdown.getItems().add(germany);
        serverDropdown.getItems().add(brazil);
        serverDropdown.getItems().add(japan);
        serverDropdown.getSelectionModel().selectFirst();

        buildLayout();
        wireButtons();
        updateStatus();
    }
    // Main puts this inside the Scene
    public Parent getView(){
        return root;
    }
    //puts everything on the screen, top to bottom
    private void buildLayout()
    {
        root.setPadding(new Insets(20));
        root.setBackground(new Background(new BackgroundFill(Color.web("#0b1020"),null,null)));

        //title 
        Label title = new Label("VPN Simulation");
        title.setFont(new Font(30));
        title.setTextFill(Color.web("#a5b4fc"));

        warningLabel.setTextFill(Color.web("#fca5a5"));
        messageBox.setPromptText("Type a message...");

        //the log box can't be typed in
        loggerArea.setEditable(false);
        loggerArea.setPrefHeight(150);

        //rows
        HBox vpnRow = new HBox(10,serverDropdown, vpnButton, statusPill);
        HBox messageRow = new HBox(10, messageBox, sendButton);

        // the 4 boxes side by side
        HBox boxes = new HBox (10, makeBox("You sent","#172554", youSentText),makeBox("Traffic Logger","#422006",loggerArea),makeBox("Hacker Intercept","#450a0a",hackerText),makeBox("VPN Server","#052e16",serverText));

        root.getChildren().addAll(title, vpnRow, messageRow, warningLabel, visualizer, boxes);


    }

    //what the buttons do
    private void wireButtons()
    {
        vpnButton.setOnAction(e -> toggleVpn());
        sendButton.setOnAction(e -> sendMessage());
    }

    //makes the white text that goes inside a box
    private Label makeBoxText(String startText){
        Label text = new Label(startText);
        text.setTextFill(Color.WHITE);
        text.setWrapText(true);
        return text;
    }
    //makes one colored box with a title on top
    private VBox makeBox(String title,String color,Node content){
        Label heading = new Label(title);
        heading.setTextFill(Color.WHITE);
        heading.setFont(new Font(16));

        VBox box = new VBox(8,heading,content);
        box.setPadding(new Insets(10));
        box.setPrefWidth(230);
        box.setBackground(new Background(new BackgroundFill(Color.web(color),null,null)));
        return box;

    }
    //turns the vpn on or off
    private void toggleVpn(){
        if(vpn.isConnected()){
            vpn.disconnect();
            serverText.setText("VPN is off.");

        }else{
            vpn.startConnecting();
            vpn.finishConnecting(serverDropdown.getValue());

        }
        updateStatus();

    }
    //changes the status text,color and button to match the VPN
    private void updateStatus()
    {
        if(vpn.isConnected()){
            statusPill.setText("VPN: Connected to " + vpn.getActiveServer().getCountry());
            statusPill.setTextFill(Color.LIMEGREEN);
            vpnButton.setText("Turn VPN off");
            serverDropdown.setDisable(true);

        }
        else{
            statusPill.setText("VPN: Disconnected");
            statusPill.setTextFill(Color.RED);
            vpnButton.setText("Turn VPN on");
            serverDropdown.setDisable(false);

        }
    }
    
    //sends the message through all the classes
    private void sendMessage()
    {
        Packet original = ClientDevice.createPacket(messageBox.getText(),client.getUserIp());
        if (original == null)
        {
            warningLabel.setText("Warning: No input!");
            return;
        }
        warningLabel.setText("");

        Packet travelling = vpn.protect(original);   // encrypted if VPN is on
        Packet arrived = vpn.receive(travelling);    // decrypted at the server

        logger.log(travelling);
        visualizer.animatePacket(travelling);

        youSentText.setText(original.getMessage() + "\nfrom " + original.getSendingIp());
        hackerText.setText(travelling.getMessage() + "\nfrom " + travelling.getSendingIp());

        if (vpn.isConnected())
            serverText.setText("Decrypted: " + arrived.getMessage() + "\nYour IP is hidden.");
        else
            serverText.setText("Not used. VPN is off.");

        loggerArea.setText(logger.getLogText());
        messageBox.clear();
    }
}

    
