import java.net.*;

public class Lab3_UdpTimeClient {
    public static void main(String[] args) throws Exception {
        DatagramSocket socket = new DatagramSocket();
        InetAddress address = InetAddress.getByName("localhost");

        byte[] data = "Time Request".getBytes();
        DatagramPacket request =
                new DatagramPacket(data, data.length, address, 7000);
        socket.send(request);

        byte[] buffer = new byte[1024];
        DatagramPacket response =
                new DatagramPacket(buffer, buffer.length);
        socket.receive(response);

        System.out.println("Server Time: " +
                new String(response.getData(), 0, response.getLength()));

        socket.close();
    }
}
