import java.io.DataInputStream;
import java.net.ServerSocket;
import java.net.Socket;

public class Lab1_EchoServer {

    public static void main(String[] args) {
        try (ServerSocket serverSocket = new ServerSocket(5344)) {
            System.out.println("Server waiting for client...");

            Socket clientSocket = serverSocket.accept();
            System.out.println("Client connected");

            DataInputStream in =
                    new DataInputStream(clientSocket.getInputStream());
            String msg = in.readUTF();
            System.out.println("Message from client: " + msg);

            clientSocket.close();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
