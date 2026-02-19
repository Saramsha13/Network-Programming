import java.net.InetAddress;
import java.net.Socket;

public class Lab2_GetSocketInformation {

    public static void main(String[] args) {

        try {
            Socket socket = new Socket("java.sun.com", 80);

            InetAddress remote = socket.getInetAddress();
            InetAddress local = socket.getLocalAddress();

            System.out.println("Remote Address: " + remote);
            System.out.println("Remote Port: " + socket.getPort());
            System.out.println("Local Address: " + local);
            System.out.println("Local Port: " + socket.getLocalPort());

            socket.close();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
