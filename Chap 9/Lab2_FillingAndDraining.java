import java.nio.CharBuffer;

public class Lab2_FillingAndDraining {
    public static void main(String[] args) {
        CharBuffer buffer = CharBuffer.allocate(50);

        buffer.put("Java NIO Buffer".toCharArray());
        buffer.flip();

        while (buffer.hasRemaining()) {
            System.out.print(buffer.get());
        }
    }
}
