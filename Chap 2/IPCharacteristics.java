import java.net.InetAddress;

public class IPCharacteristics {

    // 1. Local Loopback
    public static void testLocalLoopback() throws Exception {
        InetAddress addr = InetAddress.getLoopbackAddress();
        System.out.println("Local Loopback: " + addr.getHostAddress() + " | isLoopback=" + addr.isLoopbackAddress());
    }

    // 2. Any Local Address (0.0.0.0)
    public static void testAnyLocal() throws Exception {
        InetAddress addr = InetAddress.getByName("0.0.0.0");
        System.out.println("Any Local Address: " + addr.getHostAddress() + " | isAnyLocal=" + addr.isAnyLocalAddress());
    }

    // 3. Link Local (169.254.x.x)
    public static void testLinkLocal() throws Exception {
        InetAddress addr = InetAddress.getByName("169.254.1.2");
        System.out.println("Link Local: " + addr.getHostAddress() + " | isLinkLocal=" + addr.isLinkLocalAddress());
    }

    // 4. Site Local (Private IP)
    public static void testSiteLocal() throws Exception {
        InetAddress addr = InetAddress.getByName("192.168.1.10");
        System.out.println("Site Local: " + addr.getHostAddress() + " | isSiteLocal=" + addr.isSiteLocalAddress());
    }

    // 5. Generic Multicast
    public static void testMulticast() throws Exception {
        InetAddress addr = InetAddress.getByName("224.0.0.1");
        System.out.println("Multicast: " + addr.getHostAddress() + " | isMulticast=" + addr.isMulticastAddress());
    }

    // 6. Multicast Global
    public static void testMCGlobal() throws Exception {
        InetAddress addr = InetAddress.getByName("224.0.1.1");
        System.out.println("MC Global: " + addr.getHostAddress() + " | isMCGlobal=" + addr.isMCGlobal());
    }

    // 7. Multicast Organization Local
    public static void testMCOrgLocal() throws Exception {
        InetAddress addr = InetAddress.getByName("239.192.0.1");
        System.out.println("MC Org Local: " + addr.getHostAddress() + " | isMCOrgLocal=" + addr.isMCOrgLocal());
    }

    // 8. Multicast Site Local
    public static void testMCSiteLocal() throws Exception {
        InetAddress addr = InetAddress.getByName("239.255.0.1");
        System.out.println("MC Site Local: " + addr.getHostAddress() + " | isMCSiteLocal=" + addr.isMCSiteLocal());
    }

    // 9. Multicast Link Local
    public static void testMCLinkLocal() throws Exception {
        InetAddress addr = InetAddress.getByName("224.0.0.250");
        System.out.println("MC Link Local: " + addr.getHostAddress() + " | isMCLinkLocal=" + addr.isMCLinkLocal());
    }

    // 10. Multicast Node Local
    public static void testMCNodeLocal() throws Exception {
        InetAddress addr = InetAddress.getByName("224.0.0.2");
        System.out.println("MC Node Local: " + addr.getHostAddress() + " | isMCNodeLocal=" + addr.isMCNodeLocal());
    }

    // MAIN METHOD
    public static void main(String[] args) {
        try {
            testLocalLoopback();
            testAnyLocal();
            testLinkLocal();
            testSiteLocal();
            testMulticast();
            testMCGlobal();
            testMCOrgLocal();
            testMCSiteLocal();
            testMCLinkLocal();
            testMCNodeLocal();
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
