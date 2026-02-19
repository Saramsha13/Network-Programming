import java.net.*;

public class Lab1_UdpEchoClient {
    public static void main(String[] args) throws Exception {
        DatagramSocket socket = new DatagramSocket();
        String msg = "Hello UDP";
        byte[] buffer = msg.getBytes();

        InetAddress address = InetAddress.getByName("localhost");
        DatagramPacket packet =
                new DatagramPacket(buffer, buffer.length, address, 5000);
        socket.send(packet); // send message

        byte[] receiveBuffer = new byte[1024];
        DatagramPacket response =
                new DatagramPacket(receiveBuffer, receiveBuffer.length);
        socket.receive(response); // receive echo

        System.out.println("Server replied: " +
                new String(response.getData(), 0, response.getLength()));

        socket.close();
    }
}
