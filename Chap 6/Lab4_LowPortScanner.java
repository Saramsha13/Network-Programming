import java.net.Socket;

public class Lab4_LowPortScanner {

    public static void main(String[] args) {
        String host = "localhost";

        for (int port = 1; port <= 100; port++) {
            try {
                Socket socket = new Socket(host, port);
                System.out.println("Open port: " + port);
                socket.close();
            } catch (Exception e) {
                // Port closed
            }
        }
    }
}
