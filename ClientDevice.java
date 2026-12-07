import java.util.*;
public class ClientDevice
{
    public static void main(String [] args)
    {

        Scanner keyboard = new Scanner(System.in);
        String message, ipAddress;

        //by default, message will be unencrypted
        boolean encrypted = false;

        //ask user for their message
        System.out.println("Enter your message: ");
        message = keyboard.nextLine();
        
        while (message.length() == 0)
        {
           System.out.println("Warning: No input!");
           System.out.println("Enter your message: ");
           message = keyboard.nextLine();
        }

        //ask user for their ip address
        System.out.println("Enter your IP address: ");
        ipAddress = keyboard.nextLine();

        while (ipAddress.length() == 0)
        {
            System.out.println("Warning: No input!");
            System.out.println("Enter your IP Address: ");
            ipAddress = keyboard.nextLine();
        }
        
        ipAddress = ipAddressValidation(ipAddress);
        
        //create packet for when VPN is OFF
        //if statement block willl be here
        Packet packetVPNOff = new Packet(message, ipAddress, encrypted);
        //create packet for when VPN is OFF

        //get fake ip address
        VpnServer vpnServer = new VpnServer();
        String fakeIpAddress = vpnServer.fakeIP();

        //get encrypted message
        EncryptionMethod encryptdecrypt = new EncryptionMethod(message);
        String encryptedMessage = encryptdecrypt.encrypt(message);

        //change encrypted to true
        encrypted = true;
        Packet packetVPNOn = new Packet(encryptedMessage, fakeIpAddress, encrypted);
    }

    public static String ipAddressValidation(String ipAddress)
    {
         //ip address validation
        //numbers should be between 0-255

        //create an array to hold the parts of the ip address
        String [] ipFormat = ipAddress.split("\\.");
        //boolean var for if ipaddr nums in valid range
        boolean isNumberValid = true;

        //check if the ip address is the correct length
        if (ipFormat.length != 4)
        {
            isNumberValid = false;
        }

        //check if the numbers are within the valid range
        for (int i = 0; i < ipFormat.length; i++)
        {
            try
            {
                int number = Integer.parseInt(ipFormat[i]);
                if (number < 0 || number > 255)
                {
                    isNumberValid = false;
                }
            }
            catch (NumberFormatException e) //only happens when incorrectly formatted string is converted to a number value
            {
                isNumberValid = false;
            }
        }

        if (isNumberValid = false)
        {
            System.out.println("Invalid IP Address!");
        }

        //when everything is valid
        isNumberValid = true;
    
        return ipAddress;
    }   
}   

