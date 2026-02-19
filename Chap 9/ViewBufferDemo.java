import java.nio.ByteBuffer;
import java.nio.IntBuffer;

public class ViewBufferDemo {
    public static void main(String[] args) {

        // Step 1: Create a ByteBuffer (8 bytes = 2 integers)
        ByteBuffer byteBuffer = ByteBuffer.allocate(8);

        // Step 2: Create an IntBuffer view of the ByteBuffer
        IntBuffer intBuffer = byteBuffer.asIntBuffer();

        // Step 3: Put integers into IntBuffer
        intBuffer.put(10);
        intBuffer.put(20);

        // Step 4: Read raw bytes from ByteBuffer
        System.out.println("Reading from ByteBuffer:");
        byteBuffer.rewind();
        while (byteBuffer.hasRemaining()) {
            System.out.print(byteBuffer.get() + " ");
        }

        // Step 5: Read integers from IntBuffer
        System.out.println("\n\nReading from IntBuffer:");
        intBuffer.rewind();
        while (intBuffer.hasRemaining()) {
            System.out.print(intBuffer.get() + " ");
        }
    }
}

