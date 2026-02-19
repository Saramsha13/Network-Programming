import java.net.InetAddress;

public class Lab6_TestReachability {

    public static void main(String[] args) {
        try {
            InetAddress ia = InetAddress.getByName("www.toran-school.com");
            System.out.println(ia);

            boolean reachable = ia.isReachable(10000);
            System.out.println(reachable ? "The host is reachable" : "Not reachable");

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
