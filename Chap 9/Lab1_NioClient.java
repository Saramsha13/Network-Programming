import java.net.*;
import java.nio.*;
import java.nio.channels.*;

public class Lab1_NioClient {
    public static void main(String[] args) throws Exception {
        SocketChannel client =
            SocketChannel.open(new InetSocketAddress("localhost", 5000));

        ByteBuffer buffer = ByteBuffer.allocate(256);
        client.read(buffer);
        buffer.flip();

        System.out.println(new String(buffer.array()).trim());
        client.close();
    }
}

