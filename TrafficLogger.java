import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
public class TrafficLogger
{
    String [] logs = new String[50];
    LocalDateTime currentTime = LocalDateTime.now();
    DateTimeFormatter format = DateTimeFormatter.ofPattern("MM-dd-yyyy HH:mm:ss");

    for (int i = 0; i < logs.length; i++)
    {
        Packet packet = new Packet()
    }
    
}
