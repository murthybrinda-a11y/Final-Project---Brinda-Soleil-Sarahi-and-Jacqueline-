import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
public class TrafficLogger
{
    String [] logs = new String[50];
    DateTimeFormatter Format = DateTimeFormatter.ofPattern("MM-dd-yyyy HH:mm:ss");
    int count = 0;

    public void log(Packet packet)
    {
        LocalDateTime currentTime = LocalDateTime.now();
        String datetime = currentTime.format(Format);  //create datetime stamp for packet
        String [] logsGrpTwo = new String[logs.length * 2];
        
        if (count == logs.length) //once logs array is full, fill the logsGrpTwo array
        {
            for (int i = 0; i < logs.length; i++)
            {
                logsGrpTwo[i] = logs[i];
            }

            logs = logsGrpTwo; //make logsGrpTwo = logs
        }
        
        logs[count] = datetime + " " + packet.toString(); //add log to array logs
        count++; //increment count
    }

    public String getLogTxt()
    {
        String logTxt = "";
        for (int i = 0; i < count; i++)
        {
            logTxt = logTxt + logs[i] + "\n"; //creating the logTxt string to display all logs
        }
        return logTxt;
    }
    
}
