package gemini_lite;

import java.io.IOException;
import java.net.Socket;

public class ServerEngine {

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
}
