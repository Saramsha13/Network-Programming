import java.net.URL;

public class Lab2_URL_Basics {
    public static void main(String[] args) {
        try {
            // Simple URL creation
            URL u1 = new URL("https://google.com");
            System.out.println(new URL(u1, "files"));
            System.out.println(new URL("ftp", "toran-school.com", "/files"));
            System.out.println(new URL("http", "toran-school.com", 6565, "/files"));

            // Splitting URL components
            URL url = new URL("https://site.com:8080/files?v=123#45");
            System.out.println("Protocol : " + url.getProtocol());
            System.out.println("Host : " + url.getHost());
            System.out.println("Port : " + url.getPort());
            System.out.println("Query : " + url.getQuery());
            System.out.println("Ref : " + url.getRef());

            // Comparing URLs
            URL a = new URL("https://google.com");
            URL b = new URL("https://gooogle.com");
            System.out.println(a.equals(b) ? "Same URLs" : "Different URLs");

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
