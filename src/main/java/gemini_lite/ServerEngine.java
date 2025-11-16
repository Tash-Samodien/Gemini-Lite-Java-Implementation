package gemini_lite;

import java.io.*;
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

            String path = getPathFromUrl(req.getUrl());

            File docRoot = new File(directory).getCanonicalFile();
            File targetFile = new File(docRoot, path).getCanonicalFile();

            String content = readFile(targetFile);
// 10	Input required

//30	Redirect
//40	Temporary failure
//50	Permanent failure
//59	Bad request / protocol error

//20	Success
            Reply rep = new Reply(20, "text/gemini", content);
            rep.send(socket.getOutputStream());
        } finally {
            socket.close();
        }
    }
    //NOTE TO SELF : I should make these string cutters better and reused code like parsers into actual helper classes
    public String getPathFromUrl(String url) {
        String cut = "gemini-lite://";

        int index = url.indexOf(cut);
        String result = url.substring(cut.length()+ index);
        System.out.println(result);
        String cut2 = "/";
        int index2 = result.indexOf(cut2);
        String result2 = result.substring(index2+ cut2.length());
        System.out.println(result2);
        return "/"+ result2;
    }
//We need to be able to say the file doesn't exist and or that the folder path doesnt exist.
    private String readFile(File f) throws IOException {
        StringBuilder sb = new StringBuilder();
        try (BufferedReader reader = new BufferedReader(new FileReader(f))) {
            String line;
            while ((line = reader.readLine()) != null) {
                sb.append(line);
            }

        }
        return sb.toString();
    }

}
