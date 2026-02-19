import java.io.*;

public class Lab5_MarkResetDemo {

	public static void main(String[] args) {
		String data = "NETWORK PROGRAMMING";
        ByteArrayInputStream input =
                new ByteArrayInputStream(data.getBytes());

        // Check if mark/reset is supported
        if (input.markSupported()) {
            System.out.println("Mark is supported");
        }

        // Read first 7 characters
        for (int i = 0; i < 7; i++) {
            System.out.print((char) input.read());
        }

        // Mark the current position
        input.mark(10);

        System.out.println("\nMark set");

        // Read next characters
        for (int i = 0; i < 5; i++) {
            System.out.print((char) input.read());
        }

        // Reset to marked position
        input.reset();
        System.out.println("\nAfter reset:");

        // Read again from marked position
        for (int i = 0; i < 5; i++) {
            System.out.print((char) input.read());
        }

	}

}