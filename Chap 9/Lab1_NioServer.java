import java.net.*;
import java.nio.*;
import java.nio.channels.*;

public class Lab1_NioServer {
    public static void main(String[] args) throws Exception {
        ServerSocketChannel server = ServerSocketChannel.open();
        server.bind(new InetSocketAddress(5000));
        System.out.println("Server started...");

        SocketChannel client = server.accept(); // blocking for simplicity
        ByteBuffer buffer = ByteBuffer.wrap("Hello from Server".getBytes());
        client.write(buffer);

        client.close();
        server.close();
    }
}
