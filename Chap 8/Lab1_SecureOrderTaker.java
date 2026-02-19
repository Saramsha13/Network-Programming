import javax.net.ssl.*;
import java.io.*;
import java.security.KeyStore;
//keytool -genkeypair -alias serverkey -keyalg RSA -keystore serverkeystore.jks
public class Lab1_SecureOrderTaker {

    public static final int DEFAULT_PORT = 7000;

    public static void main(String[] args) {
        int port = DEFAULT_PORT;

        if (args.length > 0) {
            try {
                port = Integer.parseInt(args[0]);
            } catch (NumberFormatException ignored) {}
        }

        try {
            // Load KeyStore
            KeyStore keyStore = KeyStore.getInstance("JKS");
            char[] password = "password".toCharArray();

            FileInputStream fis = new FileInputStream("serverkeystore.jks");
            keyStore.load(fis, password);

            // KeyManagerFactory
            KeyManagerFactory kmf =
                    KeyManagerFactory.getInstance(KeyManagerFactory.getDefaultAlgorithm());
            kmf.init(keyStore, password);

            // SSL Context
            SSLContext sslContext = SSLContext.getInstance("TLS");
            sslContext.init(kmf.getKeyManagers(), null, null);

            // Server Socket
            SSLServerSocketFactory factory = sslContext.getServerSocketFactory();
            SSLServerSocket serverSocket =
                    (SSLServerSocket) factory.createServerSocket(port);

            System.out.println("Secure server started on port " + port);

            while (true) {
                SSLSocket socket = (SSLSocket) serverSocket.accept();
                System.out.println("Client connected");

                InputStream in = socket.getInputStream();
                int data;
                while ((data = in.read()) != -1) {
                    System.out.print((char) data);
                }

                socket.close();
                System.out.println("\nClient disconnected");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
