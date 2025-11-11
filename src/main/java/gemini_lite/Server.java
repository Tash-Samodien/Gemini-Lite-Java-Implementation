package gemini_lite;

import java.io.IOException;
import java.io.OutputStream;
import java.net.ServerSocket;
import java.net.Socket;

public class Server {
    private int port;
    private Engine engine = new Engine();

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



    public static void main(String[] args) throws IOException {

        new Server(1958).run();
    }
}
