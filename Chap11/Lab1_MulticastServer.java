package Chap11;

import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;

public class Lab1_MulticastServer {

    // Multicast IP and Port
    private static final String INET_ADDR = "224.0.0.3";
    private static final int PORT = 8888;

    public static void main(String[] args) throws Exception {

        InetAddress address = InetAddress.getByName(INET_ADDR);

        // DatagramSocket used to send data
        DatagramSocket socket = new DatagramSocket();

        for (int i = 1; i <= 5; i++) {

            String message = "Message number " + i;

            // Create packet
            DatagramPacket packet = new DatagramPacket(
                    message.getBytes(),
                    message.length(),
                    address,
                    PORT
            );

            // Send packet
            socket.send(packet);
            System.out.println("Server sent: " + message);

            Thread.sleep(1000); // 1 second delay
        }

        socket.close();
    }
}
