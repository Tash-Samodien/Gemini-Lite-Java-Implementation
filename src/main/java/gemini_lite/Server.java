package gemini_lite;

import java.io.IOException;
import java.io.OutputStream;
import java.net.ServerSocket;
import java.net.Socket;

public class Server {
    private final int port;

    public Server(int port) {
        this.port = port;
    }

    public void run() throws IOException {
        try (final var server = new ServerSocket(port)) {
            System.err.println("Listening on port " + port);
            while (true) {
                final var socket = server.accept();
                handleConnection(socket);
            }
        }
    }

    public void handleConnection(Socket socket) throws IOException {
        try {
            Request req = Request.parse(socket.getInputStream());
            System.out.println("Request recieved " + req.getUrl());
// 10	Input required
//20	Success
//30	Redirect
//40	Temporary failure
//50	Permanent failure
//59	Bad request / protocol error

            Reply rep = new Reply(20, "text/plain", "Hello World\r\n");
            rep.send(socket.getOutputStream());
        } finally {
            socket.close();
        }
    }
    public static void main(String[] args) throws IOException {
        new Server(1958).run();
    }
}
