Brinda :
- EncryptionMethod: AES encryption/decryption and Base64 encoding.
        Does the actual "VPN" work, takes a Packet and scrambles the message, swaps user's real IP with VpnServer's IP
- VirtualTunnel: Packet encapsulation and decapsulation logic. 
- VpnConnections: State machine (DISCONNECTED, CONNECTING, CONNECTED) and background Task threads.

Sarahi: 
- Packet: Network packet data fields and getters/setters. 
        Holds a String message and a String ipAddress
- VpnServer: Server location, IP, and latency properties( delay characteristics).
        Holds a server's String country (like "Japan") and its fake String newIpAddress

Soleil :
- ClientDevice: Stores the local ISP IP and generates simulated outgoing traffic. 
- TrafficLogger: Formats timestamped packet logs for the live inspector console.
- Main: Initializes the backend engine and launches the primary JavaFX Stage.

Jacqueline :
Visualizer: Custom JavaFX Pane (gridpane question mark) that draws nodes and animates packets.(visual) (connects with classes)
Vpnsimulationcontroller: Connects UI buttons, dropdowns, and status badges to VPNconnections


-> What each of the files do and how they connect each other 

Soleil's files
- The client device makes a brand new packet box with the users message and the real Ip address when the VPN is OFF. ClientDevice creates each new packet with the fictional local ISP IP when the VPN is ON. 
- Traffic loggger uses packet box and saves it text with the time stamp into an array so it can be shown in the screen
- Main starts the whole simulation and then opens up the javafx window 

Jacqueline's files 
- The Visualizer looks at the Packet class and if its encrypted or decrypted and then draws the moving shapes on the screen 
- The Vpnsimulationcontroller controls the whole simulation when someone clicks on the button on the screen it asks the ClientDevice to make a packet and then that is handed to the vpn connections so that it tells it to update  on the screen.
Jacqueline: Visualizer draws four nodes and animates a packet according to its encrypted flag. VpnSimulationController wires the buttons, dropdown, status, results and log to the other classes. 
-> Visual part and the colors 

1. Background & Words

Dark navy blue  (#0b1020 to #1e1b4b): The main background of the whole screen.

Light purple-blue (#a5b4fc): The big "VPN Simulation" title at the top.

White & light grays (#f8fafc, #f1f5f9, #e2e8f0): Almost all the readable text on the screen, including IP address and the text inside the boxes.

Dull gray (#94a3b8): The smaller sub-title and tiny helper notes inside the boxes.

Plain white & black: The words inside the buttons (white) and the status pill (white or black).

2. Buttons & Typing Box

Bright purple-blue (#6366f1 to #4338ca): The "Turn VPN on/off" button and the outline around the typing box.

Dark gray-blue (#1e293b): The inside of the box where the message is typed.

Bright green (#34d399 to #059669): The "Send message" button.

3. The Status  (Changes color by itself)

Red (#d20f39): Shows when the VPN is Disconnected.

Orange (#df8e1d): Shows while the VPN is Connecting...

Green (#40a02b): Shows when the VPN is Connected.

4. The 4 Boxes at the Bottom
 
1. You sent: Dark blue inside (#172554) with a bright blue outline (#3b82f6).

2. Traffic Logger: Dark brown inside (#422006) with a bright yellow outline (#eab308).

3. Hacker Intercept: Dark red inside (#450a0a) with a bright red outline (#ef4444).

4. VPN Server: Dark green inside (#052e16) with a bright green outline (#22c55e).


Sarahi's files:
- Packet holds the message, visible IP and encrypted flag.
- VpnServer holds the country, replacement IP and delay.

Brinda's files
- EncryptionMethod encrypts and decrypts with AES-GCM and encodes ciphertext as Base64. 
- VirtualTunnel wraps and unwraps packets. 
- VpnConnections manages states, connects on a background JavaFX Task and routes packets.


Flow: Main → controller → ClientDevice creates Packet → VpnConnections optionally protects it and passes it through VirtualTunnel → TrafficLogger records it → Visualizer animates it → receiving result is decrypted if needed.