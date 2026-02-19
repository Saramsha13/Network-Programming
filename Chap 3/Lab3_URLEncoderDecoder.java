import java.net.URLEncoder;
import java.net.URLDecoder;

public class Lab3_URLEncoderDecoder {
    public static void main(String[] args) {
        try {
            // Encoding
            String e1 = URLEncoder.encode("This string has spaces", "UTF-8");
            String e2 = URLEncoder.encode("This*string*has*asterisk", "UTF-8");
            String e3 = URLEncoder.encode("This%string%has%percentage", "UTF-8");
            String e4 = URLEncoder.encode("This+string+has+pluses", "UTF-8");

            System.out.println("Encodings: \n"+ e1 +"\n"+ e2 +"\n"+ e3 +"\n"+ e4 +"\n");

            // Decoding
            System.out.println("Decodings:");

            System.out.println(URLDecoder.decode(e1, "UTF-8"));
            System.out.println(URLDecoder.decode(e2, "UTF-8"));
            System.out.println(URLDecoder.decode(e3, "UTF-8"));
            System.out.println(URLDecoder.decode(e4, "UTF-8"));

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
