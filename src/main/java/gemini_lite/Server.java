package gemini_lite;

import java.io.IOException;
import java.net.ServerSocket;

public class Server {
    private int port;
    private ServerEngine engine = new ServerEngine();

    public Server(int port) {
        this.port = port;
    }

    public void run() throws IOException {
        try (final var server = new ServerSocket(port)) {
            System.err.println("Listening on port " + port);
            while (true) {
                final var socket = server.accept();
                engine.handleConnection(socket);
            }
        }
    }
}
