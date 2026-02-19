import java.nio.*;

public class Lab3_Slicing {

	public static void main(String[] args) {
		// ---------- BYTE BUFFER ----------
        ByteBuffer byteBuffer = ByteBuffer.allocate(10);
        byteBuffer.put("HELLOWORLD".getBytes());

        byteBuffer.position(5); // Move position
        ByteBuffer byteSlice = byteBuffer.slice(); // Slice from position

        System.out.println("ByteBuffer Slice:");
        while (byteSlice.hasRemaining()) {
            System.out.print((char) byteSlice.get());
        }

        System.out.println("\n");

        // // ---------- INT BUFFER ----------
        // IntBuffer intBuffer = IntBuffer.allocate(6);
        // intBuffer.put(new int[]{1, 2, 3, 4, 5, 6});

        // intBuffer.position(3);
        // IntBuffer intSlice = intBuffer.slice();

        // System.out.println("IntBuffer Slice:");
        // while (intSlice.hasRemaining()) {
        //     System.out.print(intSlice.get() + " ");
        // }

        // System.out.println("\n");

        // // ---------- CHAR BUFFER ----------
        // CharBuffer charBuffer = CharBuffer.allocate(8);
        // charBuffer.put(new char[]{'J','A','V','A','N','I','O','!'});

        // charBuffer.position(4);
        // CharBuffer charSlice = charBuffer.slice();

        // System.out.println("CharBuffer Slice:");
        // while (charSlice.hasRemaining()) {
        //     System.out.print(charSlice.get());
        // }

        // System.out.println("\n");

        // // ---------- FLOAT BUFFER ----------
        // FloatBuffer floatBuffer = FloatBuffer.allocate(5);
        // floatBuffer.put(new float[]{1.1f, 2.2f, 3.3f, 4.4f, 5.5f});

        // floatBuffer.position(2);
        // FloatBuffer floatSlice = floatBuffer.slice();

        // System.out.println("FloatBuffer Slice:");
        // while (floatSlice.hasRemaining()) {
        //     System.out.print(floatSlice.get() + " ");
        // }

	}

}
