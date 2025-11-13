package gemini_lite;

import java.io.*;
import java.net.Socket;

//Client               Server
//-------------------------------------------------------
//OutputStream ──----──>  InputStream
//InputStream   <──---── OutputStream

public class ClientEngine {
    public void open(String host, int port, String url) throws IOException {
        try(Socket socket = new Socket(host, port)) {
            InputStream in = socket.getInputStream();
            OutputStream out = socket.getOutputStream();
            //urlpassed over to my request
            Request req = new Request(url);
            req.send(out);

            Reply rep = Reply.parse(in);
            System.out.println(rep.getStatus() + " " + rep.getTypeOfData());
            System.out.println(rep.getBody());

        }

    }
}
