public class Packet {
    private String message;
    private String ipAddress;   
    private boolean encrypted;

    public Packet(String message, String ipAddress, boolean encrypted) {
        this.message = message;
        this.ipAddress = ipAddress;
        this.encrypted = encrypted;
    }

    public String getMessage() 
    { 
        return message;
    }
    public void setMessage(String message) 
    { 
        this.message = message; 
    }

    public String getIpAddress() 
    { 
        return ipAddress; 

    }
    public void setIpAddress(String ipAddress) 
    {
         this.ipAddress = ipAddress; 
    }

    public boolean isEncrypted() 
    { 
        return encrypted; 
    }
    public void setEncrypted(boolean encrypted) 
    { 
        this.encrypted = encrypted; 
    }

    @Override
    public String toString() 
    {
        return "[IP=" + ipAddress + " | encrypted=" + encrypted + " | msg=" + message + "]";
    }
}
