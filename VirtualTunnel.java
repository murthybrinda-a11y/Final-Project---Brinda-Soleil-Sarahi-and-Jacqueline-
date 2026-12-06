public class VirtualTunnel 
{
    private EncryptionMethod encryption;

    public VirtualTunnel(EncryptionMethod encryption) 
    {
        this.encryption = encryption;
    }

    // Scramble the message and swap the real IP for the VPN server's IP
    public Packet encapsulate(Packet original, VpnServer server) {
        String scrambled = encryption.encrypt(original.getMessage());
        Packet packet = new Packet(scrambled, server.getNewIpAddress(), true);
        packet.setReceivingIp(server.getNewIpAddress());
        return packet;
    }

    // Unscramble the message (the IP stays as the VPN server's IP)
    public Packet decapsulate(Packet packetTravelling) 
    {
        String readable = encryption.decrypt(packetTravelling.getMessage());
        return new Packet(readable, packetTravelling.getSendingIp(), packetTravelling.getReceivingIp(), false);
    }
}
