package gemini_lite;

import java.io.IOException;
import java.io.OutputStream;

public class Reply {
    private final int status;
    private final String typeOfData;
    private final String body;

    public Reply(int status, String typeOfData, String body) {
        this.status = status;
        this.typeOfData = typeOfData;
        this.body = body;
    }

    public void send (OutputStream out) throws IOException {
        String header = status + " " + typeOfData + "\r\n";
        out.write(header.getBytes());
        if (body != null) {
            out.write(body.getBytes());
        }
        out.flush();
    }
}
