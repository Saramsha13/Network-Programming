import java.io.*;
import java.net.*;
import java.util.concurrent.*;
import java.util.logging.*;

public class Lab3_JHTTP {

    private static final Logger logger =
            Logger.getLogger(Lab3_JHTTP.class.getName());

    private static final int THREADS = 20;
    private static final String INDEX_FILE = "index.html";

    private final File rootDir;
    private final int port;

    // Constructor
    public Lab3_JHTTP(File rootDir, int port) throws IOException {
        if (!rootDir.isDirectory())
            throw new IOException("Invalid directory");

        this.rootDir = rootDir;
        this.port = port;
    }

    // Start HTTP server
    public void start() throws IOException {
        ExecutorService pool =
                Executors.newFixedThreadPool(THREADS);

        try (ServerSocket server = new ServerSocket(port)) {
            logger.info("Server running on port " + port);
            logger.info("Document root: " + rootDir.getAbsolutePath());

            while (true) {
                Socket client = server.accept();
                pool.execute(new RequestProcessor(client));
            }
        }
    }

    public static void main(String[] args) {

        // Default values
        File rootDir = new File(".");
        int port = 8080;

        try {
            if (args.length == 1) {
                port = Integer.parseInt(args[0]);
            } else if (args.length == 2) {
                rootDir = new File(args[0]);
                port = Integer.parseInt(args[1]);
            }

            new Lab3_JHTTP(rootDir, port).start();

        } catch (Exception e) {
            logger.log(Level.SEVERE, e.getMessage());
            System.out.println("Usage:");
            System.out.println("java Lab3_JHTTP <port>");
            System.out.println("java Lab3_JHTTP <dir> <port>");
        }
    }

    // Handles each client request
    private class RequestProcessor implements Runnable {

        private final Socket socket;

        RequestProcessor(Socket socket) {
            this.socket = socket;
        }

        @Override
        public void run() {
            try (BufferedReader in =
                         new BufferedReader(
                                 new InputStreamReader(socket.getInputStream()));
                 OutputStream out = socket.getOutputStream()) {

                String request = in.readLine();
                if (request == null) return;

                String file = request.split(" ")[1];
                if (file.equals("/"))
                    file = "/" + INDEX_FILE;

                File target = new File(rootDir, file.substring(1));

                if (target.exists() && target.isFile()) {

                    byte[] data =
                            new FileInputStream(target).readAllBytes();

                    out.write(("HTTP/1.1 200 OK\r\n" +
                               "Content-Length: " + data.length + "\r\n" +
                               "Content-Type: text/html\r\n\r\n")
                               .getBytes());
                    out.write(data);

                } else {
                    out.write(("HTTP/1.1 404 Not Found\r\n\r\n" +
                               "<h1>404 File Not Found</h1>")
                               .getBytes());
                }

            } catch (IOException e) {
                logger.log(Level.WARNING, e.getMessage());
            }
        }
    }
}
