package gemini_lite;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.URI;
import java.net.URISyntaxException;

public class Proxy {
    static URI uri;

    public static void main(String[] args) throws IOException, URISyntaxException {
        //main idea from the lab goes as follws for poxy:
        ///pipeline ==== client ---> proxy ----> server
        int port = Integer.parseInt(args[0]);
        String hostname;

        try(final var serverSocket = new ServerSocket(port)) {
            System.err.println("Listening on port " + port);

            while(true) {
                Socket clientSocket = serverSocket.accept();
                handleClient(clientSocket);
            }
        }
    }
    private static void handleClient(Socket clientSocket) throws IOException, URISyntaxException {
        try(clientSocket) {
            //requests to send out
            Request req = Request.parse(clientSocket.getInputStream());
            uri = new URI (req.getUrl());
            String hostname = uri.getHost();
            String path = uri.getPath();
            int port = uri.getPort();

            Socket trueServerSocket = new Socket(hostname, port);

            trueServerSocket.getOutputStream().write((req.getUrl() + "\r\n").getBytes());
            trueServerSocket.getOutputStream().flush();



            //incoming reps
            Reply rep = Reply.parse(trueServerSocket.getInputStream());
            rep.send(trueServerSocket.getOutputStream());

        }

    }
}
