import java.net.URI;

public class Lab1_URI_Basics {
    public static void main(String[] args) {
        try {
            // URI creation
            System.out.println(new URI("https://google.com"));
            System.out.println(new URI("tel:+1-800-8800-9923"));
            System.out.println(new URI("http://xml.com/...#id=_hbc"));
            System.out.println(new URI("http", "//ibiblio.org", null));
            System.out.println(new URI("ftp", "/javafaq/index.shtml", "today"));

            // Splitting URI components
            URI u1 = new URI("tel:+1-1024-520-632");
            System.out.println("Scheme: "+ u1.getScheme());
            System.out.println("Scheme Specific Part: "+u1.getSchemeSpecificPart());

            URI web = new URI("http://xml.com/...#id=_hbc");
            System.out.println("Web Scheme: "+web.getScheme());
            System.out.println("Web Fragment: "+web.getFragment());

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
