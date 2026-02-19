import java.nio.CharBuffer;

public class Lab4_Duplicating {

	public static void main(String[] args) {
		CharBuffer buffer = CharBuffer.allocate(5);
        buffer.put('A');
        buffer.put('B');
        buffer.put('C');
        buffer.flip();

        CharBuffer duplicateBuffer = buffer.duplicate();

        duplicateBuffer.put(1, 'Z');

        System.out.print("Original Buffer:");
        while (buffer.hasRemaining()) {
            System.out.print(buffer.get() + " ");
        }
        System.out.print("\nDuplicate Buffer:");
        while (duplicateBuffer.hasRemaining()) {
            System.out.print(duplicateBuffer.get() + " ");
        }

	}

}