import java.net.*;
import java.util.Date;

public class Lab3_UdpTimeServer {
    public static void main(String[] args) throws Exception {
        DatagramSocket socket = new DatagramSocket(7000);
        System.out.println("Time Server Started...");

        while (true) {
            byte[] buffer = new byte[1024];
            DatagramPacket request =
                    new DatagramPacket(buffer, buffer.length);
            socket.receive(request);

            // handle each client in new thread
            new Thread(() -> {
                try {
                    String time = new Date().toString();
                    byte[] data = time.getBytes();

                    DatagramPacket response = new DatagramPacket(
                            data, data.length,
                            request.getAddress(), request.getPort());
                    socket.send(response);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }).start();
        }
    }
}
