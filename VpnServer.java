import java.util.Random;
public class VpnServer 
{
    private final String country;
    private final String newIpAddress;
    private final int delayMs;   
    
    public VpnServer(String country, int delayMs) 
    {
        this.country = country;
        this.newIpAddress = fakeIP();
        this.delayMs = delayMs;
    }
    
    //adding empty constructor
    public VpnServer()
    {
        this.newIpAddress = fakeIP();
    }

    public String fakeIP() //soleil - hey queen had to delete the hideIP method bc it was creating a type mismatch error on client
    {
        Random rand= new Random();
        String ip="";
        while (ip.equals(""))
        {
            ip="10." + rand.nextInt(256)+"." + rand.nextInt(256)+ "."+ rand.nextInt(256);

        }
        return ip;
    }
    //public void hideIP(Packet packet)
    //{
     //   packet.setSendingIp(newIpAddress);
  //  }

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
