package Chap11;

import java.net.DatagramPacket;
import java.net.InetAddress;
import java.net.MulticastSocket;

public class Lab1_MulticastClient {

    private static final String INET_ADDR = "224.0.0.3";
    private static final int PORT = 8888;

    public static void main(String[] args) throws Exception {

        InetAddress address = InetAddress.getByName(INET_ADDR);

        // Create MulticastSocket to receive data
        MulticastSocket socket = new MulticastSocket(PORT);

        // Join multicast group
        socket.joinGroup(address);

        byte[] buffer = new byte[256];

        System.out.println("Client started. Waiting for messages...\n");

        while (true) {
            DatagramPacket packet = new DatagramPacket(buffer, buffer.length);

            // Receive message
            socket.receive(packet);

            String message = new String(
                    packet.getData(),
                    0,
                    packet.getLength()
            );

            System.out.println("Client received: " + message);
        }
    }
}

