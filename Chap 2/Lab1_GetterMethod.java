import java.net.InetAddress;
import java.net.UnknownHostException;

public class Lab1_GetterMethod {

    public static void main(String[] args) {

        try {
            // 1. Print IP from hostname
            InetAddress fb = InetAddress.getByName("www.facebook.com");
            System.out.println("Facebook: " + fb);

            // 2. Print host details from IP
            InetAddress ip = InetAddress.getByName("163.70.145.35");
            System.out.println("ip: " + ip);
            System.out.println("Canonical Hostname: " + ip.getCanonicalHostName());
            System.out.println("Host Address: " + ip.getHostAddress());
            System.out.println("Raw Address Bytes: " + java.util.Arrays.toString(ip.getAddress()));

        } catch(UnknownHostException ex) { 
            System.out.println("Unknown Host Exception : " + ex.getMessage()); 
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
