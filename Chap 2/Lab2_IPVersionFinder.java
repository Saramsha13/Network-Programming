import java.net.InetAddress;

public class Lab2_IPVersionFinder {

    public static int getIpVersion(InetAddress ia) {
        int length = ia.getAddress().length;
        return (length == 4) ? 4 : (length == 16 ? 6 : -1);
    }

    public static void main(String[] args) {
        check("163.70.145.35");                          // valid IPv4
        check("1050:0:0:0:5:600:300c:326b");             // valid IPv6
        check("100.300.200.222.2");                      // invalid IP
    }

    static void check(String ip) {
        try {
            InetAddress ia = InetAddress.getByName(ip);
            System.out.println(ip + " → IPv" + getIpVersion(ia));
        } catch (Exception e) {
            System.out.println(ip + " → Invalid IP");
        }
    }
}
