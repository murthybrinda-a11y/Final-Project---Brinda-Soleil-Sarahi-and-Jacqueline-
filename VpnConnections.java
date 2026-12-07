
public class VpnConnections 
{
    public static final String DISCONNECTED = "DISCONNECTED";
    public static final String CONNECTING = "CONNECTING";
    public static final String CONNECTED = "CONNECTED";

    private String state = DISCONNECTED;
    private VirtualTunnel tunnel;
    private VpnServer activeServer;

    public VpnConnections(VirtualTunnel tunnel) 
    {
        this.tunnel = tunnel;
    }

    public String getState() 
    { 
        return state; 
    }
    public boolean isConnected() 
    { 
        return state.equals(CONNECTED); 

    }
    public VpnServer getActiveServer() 
    { 
        return activeServer; 
    }

    // Step 1: the user pressed "Turn VPN on"
    public void startConnecting() 
    {
        state = CONNECTING;
    }

    // Step 2: the connection is ready
    public void finishConnecting(VpnServer server) 
    {
        activeServer = server;
        state = CONNECTED;
    }

    public void disconnect()
    {
        activeServer = null;
        state = DISCONNECTED;
    }

    public Packet protect(Packet original) 
    {
        if (isConnected()) 
        {
            return tunnel.encapsulate(original, activeServer);
        }
        return original;   
    }

    public Packet receive(Packet packetTravelling)
    {
        if (packetTravelling.isEncrypted())
        {
            return tunnel.decapsulate(packetTravelling);
        }
        return packetTravelling;
    }
}