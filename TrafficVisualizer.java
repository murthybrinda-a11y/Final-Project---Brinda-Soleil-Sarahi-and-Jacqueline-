
import javafx.animation.TranslateTransition;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.text.Text;
import javafx.util.Duration;

// Draws 4 circles and moves a dot across them.
// Green dot = encrypted (VPN on), red dot = plain text (VPN off)
public class TrafficVisualizer extends Pane
{
    public TrafficVisualizer()
    {
        setPrefSize(900, 150);

        addNode(100, "You", Color.web("#3b82f6"));
        addNode(330, "Hacker", Color.web("#ef4444"));
        addNode(560, "VPN Server", Color.web("#22c55e"));
        addNode(790, "Website", Color.web("#a5b4fc"));
    }

    // draws one circle with a name under it
    private void addNode(double x, String name, Color color)
    {
        Circle circle = new Circle(x, 60, 30, color);

        Text label = new Text(x - 30, 110, name);
        label.setFill(Color.WHITE);

        getChildren().addAll(circle, label);
    }

    // moves a dot from You to Website
    public void animatePacket(Packet packet)
    {
        Circle dot = new Circle(100, 60, 12);

        if (packet.isEncrypted())
            dot.setFill(Color.LIMEGREEN);
        else
            dot.setFill(Color.RED);

        getChildren().add(dot);

        TranslateTransition move = new TranslateTransition(Duration.seconds(2), dot);
        move.setByX(690);                               // from x=100 to x=790
        move.setOnFinished(e -> getChildren().remove(dot));
        move.play();
    }
}
