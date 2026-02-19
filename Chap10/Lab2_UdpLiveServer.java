import java.net.*;

public class Lab2_UdpLiveServer {
    public static void main(String[] args) throws Exception {
        DatagramSocket socket = new DatagramSocket(6000);
        byte[] buffer = new byte[1024];
        System.out.println("Live UDP Server Started...");

        while (true) {
            DatagramPacket packet = new DatagramPacket(buffer, buffer.length);
            socket.receive(packet);

            String msg = new String(packet.getData(), 0, packet.getLength());
            System.out.println("Client: " + msg);

            String reply = "Received: " + msg;
            byte[] replyData = reply.getBytes();

            DatagramPacket response = new DatagramPacket(
                    replyData, replyData.length,
                    packet.getAddress(), packet.getPort());
            socket.send(response);

            if (msg.equalsIgnoreCase("exit"))
                break;
        }
        socket.close();
    }
}
