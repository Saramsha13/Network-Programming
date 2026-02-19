import java.net.*;
import java.util.Date;

public class Lab1_URLConnectionProperties {
	public static void main(String[] args) {
		try {
			URL url = new URL("https://google.com");
			URLConnection uc = url.openConnection();

			System.out.println("Date: " + new Date(uc.getDate()));
			System.out.println("Content-Type: " + uc.getContentType());
			System.out.println("Content-Length: " + uc.getContentLength());
			System.out.println("Expiration: " + new Date(uc.getExpiration()));
			System.out.println("Last Modified: " + new Date(uc.getLastModified()));

		} catch (Exception e) {
			System.out.println("Error: " + e.getMessage());
		}
	}
}