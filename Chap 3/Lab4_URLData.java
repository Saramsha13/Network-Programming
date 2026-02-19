import java.io.InputStream;
import java.net.URL;
import java.net.URLConnection;

public class Lab4_URLData {
    public static void main(String[] args) {
        try {
            // Reading with openStream()
            InputStream in1 = new URL("https://google.com").openStream();
            int c1; while ((c1 = in1.read()) != -1) System.out.print((char)c1);

            // Reading with openConnection()
            URLConnection con = new URL("https://google.com").openConnection();
            InputStream in2 = con.getInputStream();
            int c2; while ((c2 = in2.read()) != -1) System.out.print((char)c2);

            // URLData behavior with openStream
            InputStream in3 = new URL("https://google.com").openStream();
            int c3; while ((c3 = in3.read()) != -1) System.out.print((char)c3);

            // URLData behavior with openConnection
            URLConnection con2 = new URL("https://facebook.com").openConnection();
            InputStream in4 = con2.getInputStream();
            int c4; while ((c4 = in4.read()) != -1) System.out.print((char)c4);

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
