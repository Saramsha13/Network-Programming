import java.io.IOException;
import java.net.ServerSocket;

public class Lab1_RandomPort {

    public static void main(String[] args) {
        try {
            // Creating ServerSocket with port 0 lets OS choose a free port
            ServerSocket socket = new ServerSocket(0);

            // Display the allocated port number
            System.out.println("Server running on port: " + socket.getLocalPort());

            socket.close(); // Close socket after use
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
