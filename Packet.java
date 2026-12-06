public class Packet 
{
    private String message;
    private String sendingIp;   
    private boolean encrypted;
    private String receivingIp;

    public Packet(String message, String ipAddress, boolean encrypted)
    {
        this.message = message;
        this.sendingIp = ipAddress;
        this.receivingIp = null;
        this.encrypted = encrypted;
    }

    public Packet(String message, String sendingIp, String receivingIp) 
    {
        this.message = message;
        this.sendingIp = sendingIp;
        this.receivingIp = receivingIp;
        this.encrypted = false;
    }

    public Packet(String message, String sendingIp, String receivingIp, boolean encrypted)
    {
        this.message = message;
        this.sendingIp = sendingIp;
        this.receivingIp = receivingIp;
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


    public String getSendingIp()
    {
        return sendingIp; 
    }

    public void setSendingIp(String sendingIp)
    {
        this.sendingIp = sendingIp;
    }

    public String getReceivingIp()
    {
        return receivingIp;
    }

    public void setReceivingIp(String receivingIp)
    {
        this.receivingIp = receivingIp;
    }

    public String getIpAddress()
    {
        return sendingIp;
    }

    public void setIpAddress(String ipAddress)
    {
        this.sendingIp = ipAddress;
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
        return "[sendingIp=" + sendingIp + " | receivingIp=" + receivingIp + " | encrypted=" + encrypted + " | message=" + message + "]";
    }
}
