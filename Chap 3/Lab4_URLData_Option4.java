import java.io.InputStream;
import java.net.URL;
import java.net.URLConnection;

public class Lab4_URLData_Option4 {
    public static void main(String[] args) {
        try {
            // Reading with openStream()
            InputStream in1 = new URL("https://google.com").openStream();
            while (in1.read() != -1) {}      // read fully but do not print
            System.out.println("Successfully received data from google.com using openStream().");

            // Reading with openConnection()
            URLConnection con = new URL("https://google.com").openConnection();
            InputStream in2 = con.getInputStream();
            while (in2.read() != -1) {}
            System.out.println("Successfully received data from google.com using openConnection().");

            // Behavior with openStream()
            InputStream in3 = new URL("https://google.com").openStream();
            while (in3.read() != -1) {}
            System.out.println("Successfully received data again from google.com using openStream().");

            // Behavior with openConnection()
            URLConnection con2 = new URL("https://facebook.com").openConnection();
            InputStream in4 = con2.getInputStream();
            while (in4.read() != -1) {}
            System.out.println("Successfully received data from facebook.com using openConnection().");

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
