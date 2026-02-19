import java.net.*;

public class Lab2_AllMIMEHeaders {
	public static void main(String[] args) {
		try {
			URL url = new URL("https://toran-school.com");
			URLConnection uc = url.openConnection();

			for (int i = 1; ; i++) {
				String value = uc.getHeaderField(i);
				if (value == null) break;

				String key = uc.getHeaderFieldKey(i);
				System.out.println(key + " : " + value);
			}
		} catch (Exception e) {
			System.out.println("Error: " + e.getMessage());
		}
	}
}