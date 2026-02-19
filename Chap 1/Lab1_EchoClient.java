import java.io.DataOutputStream;
import java.net.Socket;

public class Lab1_EchoClient {

	public static void main(String[] args) {
		try(Socket socket = new Socket("localhost", 5344)) {
			System.out.println(">>connected to server .. .");
			DataOutputStream d = new DataOutputStream(socket.getOutputStream());
			d.writeUTF("Hello, From the Client Side Saramsha Lab Test");
			d.flush();
			d.close();
			
			socket.close();
		} catch (Exception e) {
			System.out.println("Exception: " + e.getMessage());
		}
	}
}
