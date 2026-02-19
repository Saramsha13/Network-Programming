import java.net.*;
import java.util.Scanner;

public class Lab2_UdpLiveClient {
    public static void main(String[] args) throws Exception {
        DatagramSocket socket = new DatagramSocket();
        Scanner sc = new Scanner(System.in);
        InetAddress address = InetAddress.getByName("localhost");

        while (true) {
            System.out.print("Enter message: ");
            String msg = sc.nextLine();
            byte[] data = msg.getBytes();

            DatagramPacket packet =
                    new DatagramPacket(data, data.length, address, 6000);
            socket.send(packet);

            byte[] buffer = new byte[1024];
            DatagramPacket response =
                    new DatagramPacket(buffer, buffer.length);
            socket.receive(response);

            System.out.println("Server: " +
                    new String(response.getData(), 0, response.getLength()));

            if (msg.equalsIgnoreCase("exit"))
                break;
        }
        socket.close();
        sc.close();
    }
}
