package gemini_lite;

import java.io.IOException;
import java.net.Socket;

public class ServerEngine {
// The ServerEngine acts as a middleman of sorts between the client and the server and the clientEngine
// -- It's main job is to process the requests recieved from the client and send replies

    //Client                     Server
//--------                   --------
//OutputStream goes to   InputStrema
//InputStream  goest to   OutputStream
    public void handleConnection(Socket socket, String directory) throws IOException {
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
