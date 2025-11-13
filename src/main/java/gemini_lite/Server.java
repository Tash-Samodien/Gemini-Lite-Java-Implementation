package gemini_lite;

import java.io.IOException;
import java.net.ServerSocket;

public class Server {
    private int port;
    private static ServerEngine engine = new ServerEngine();

    public Server(int port) {
        this.port = port;
    }
// /tmp/docroot/files
    //INPUT ===== java -cp target/bcs2110-2025.jar gemini_lite.Server <directory> [<port>]
public static void main(String[] args) throws IOException {
    String directory = args[0];
    String port = args[1];
    run(directory, port);
}

public static void run(String directory, String port) throws IOException {
        try (final var server = new ServerSocket(Integer.parseInt(port))) {
            System.err.println("Listening on port " + port);
            while (true) {
                final var socket = server.accept();
                engine.handleConnection(socket);
            }
        }
    }
}