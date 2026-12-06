public class VpnServer 
{
    private final String country;
    private final String newIpAddress;
    private final int delayMs;   
    
    public VpnServer(String country, String newIpAddress, int delayMs) 
    {
        this.country = country;
        this.newIpAddress = newIpAddress;
        this.delayMs = delayMs;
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
