import java.util.Random;
public class VpnServer 
{
    private final String country;
    private final String newIpAddress;
    private final int delayMs;   
    
    public VpnServer(String country, int delayMs) 
    {
        this.country = country;
        this.newIpAddress = fakeIp();
        this.delayMs = delayMs;
    }
    
    //adding empty constructor
    public VpnServer()
    {
        this.country = " ";
        this.newIpAddress = fakeIp();
        this.delayMs = 0;
    }


    public String fakeIp()
    {

        Random rand = new Random();
        String ip = "";
        int count = 0;

        while (count < 3)
        {
            ip = "10." + rand.nextInt(256) + "."+ rand.nextInt(256) + "."+ rand.nextInt(256);
            count++;
        }

        return ip;
    }


    public String getCountry() 
    { 
        return country; 

    }
    public String getNewIpAddress() 
    { 
        return newIpAddress; 

    }
    public int getDelayMs() 
    { 
        return delayMs; 

    }

    @Override
    public String toString() 
    { 
        return country + " (" + delayMs + " ms)"; 
    }
}
