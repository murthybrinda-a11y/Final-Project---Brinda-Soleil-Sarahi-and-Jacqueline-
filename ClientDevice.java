public class ClientDevice
{    
    private String userIp;
    
    public ClientDevice(String userIp)
    {
        this.userIp = userIp;
    }

    public String getUserIp()
    {
        return userIp;    
    }
    
    public static Packet createPacket(String message, String userIp)
     {
        if(message == null || message.trim().isEmpty())
        {
        return null;
        }
        Packet packet = new Packet(message, userIp,"93.184.216.34",false);
        return packet;
        //creates a new packet for when the vpn is off (DISCONNECTED)
    }
}
