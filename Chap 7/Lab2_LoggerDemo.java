import java.io.IOException;
import java.net.InetAddress;
import java.net.ServerSocket;
import java.util.logging.Level;
import java.util.logging.Logger;

public class Lab2_LoggerDemo {

    public static void main(String[] args) {
        // Create a global logger
        Logger log = Logger.getLogger(Logger.GLOBAL_LOGGER_NAME);

        try {
            // Create ServerSocket bound to local host
            ServerSocket socket =
                    new ServerSocket(8080, 10, InetAddress.getLocalHost());

            // Log successful creation
            log.log(Level.INFO, "Server socket created successfully");

            socket.close();
        } catch (IOException e) {
            // Log error message
            log.log(Level.SEVERE, e.getMessage());
        }
    }
}
