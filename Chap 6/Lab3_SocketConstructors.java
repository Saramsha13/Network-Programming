import java.net.InetAddress;
import java.net.Socket;

public class Lab3_SocketConstructors {

    public static void main(String[] args) {

        try {
            // Constructor 1: Host + Port
            Socket s1 = new Socket("www.oreilly.com", 80);
            s1.close();

            // Constructor 2: InetAddress + Port
            InetAddress host = InetAddress.getByName("www.oreilly.com");
            Socket s2 = new Socket(host, 80);
            s2.close();

            // Constructor 3: Host + Port + Local Address + Local Port
            InetAddress local = InetAddress.getLocalHost();
            Socket s3 = new Socket("www.oreilly.com", 80, local, 0);
            s3.close();

            // Constructor 4: InetAddress + Port + Local Address + Local Port
            Socket s4 = new Socket(host, 80, local, 0);
            s4.close();

            System.out.println("All socket constructors executed successfully");

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
