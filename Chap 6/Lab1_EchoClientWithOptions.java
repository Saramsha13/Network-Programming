import java.io.DataOutputStream;
// import java.net.InetAddress;
import java.net.Socket;

public class Lab1_EchoClientWithOptions {

    public static void main(String[] args) {

        try {
            // InetAddress localAddr = InetAddress.getLocalHost();

            // Socket socket = new Socket(
            //         "localhost",      // server
            //         5344,             // port
            //         localAddr,        // bind address
            //         0                 // auto local port
            // );
            Socket socket = new Socket("localhost", 5344);

            // TCP socket options
            socket.setTcpNoDelay(true);
            socket.setSoTimeout(5000);
            socket.setSoLinger(true, 5);
            socket.setSendBufferSize(4096);
            socket.setReceiveBufferSize(4096);
            socket.setKeepAlive(true);

            System.out.println("Connected to server");

            DataOutputStream out =
                    new DataOutputStream(socket.getOutputStream());
            out.writeUTF("Hello from client with socket options");
            out.flush();

            socket.close();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
