import java.net.InetAddress;

public class Lab5_SpamCheck {

    private static final String BLACKLIST = "sbl.spamhaus.org";

    private static String reverseIp(String ip) {
        String[] parts = ip.split("\\.");
        return parts[3] + "." + parts[2] + "." + parts[1] + "." + parts[0];
    }

    private static boolean isSpam(String ip) {
        try {
            // Reverse IP
            String reversed = reverseIp(ip);

            // Example: 1.2.3.4 → 4.3.2.1.sbl.spamhaus.org
            String query = reversed + "." + BLACKLIST;

            // If DNS lookup succeeds → IP is in spam list
            InetAddress.getByName(query);

            return true; // IP found → spam
        } 
        catch (Exception e) {
            return false; // DNS failed → not spam
        }
    }

    // Print result
    private static void printResult(String ip) {
        if (isSpam(ip)) {
            System.out.println(ip + " is a spam IP");
        } 
        else {
            System.out.println(ip + " is NOT a spam IP");
        }
    }

    public static void main(String[] args) {

        String testIp = "192.168.10.76"; // Private IP → always "not spam"
        printResult(testIp);

        // Try a real public IP here to test:
        // printResult("104.244.72.115");
    }
}
