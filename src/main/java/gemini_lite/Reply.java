package gemini_lite;

import java.io.IOException;
import java.io.InputStream;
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

    public int getStatus() {
        return status;
    }
    public String getTypeOfData() {
        return typeOfData;
    }
    public String getBody() {
        return body;
    }
    // 20 text/gemini\r\n
    /// A response header consists of a two digit status code, possibly followed some additional information
    /// (which depends upon the response being sent), always followed by a CR and LF

    public static Reply parse(InputStream in) throws IOException {
        StringBuilder sb = new StringBuilder();
        int prev = -1;
        int c;
        while ((c = in.read()) != -1) {
            if (prev == '\r' && c == '\n') {
                break;
            }
            if (c != '\r') {
                sb.append((char) c);
            }
            prev = c;
        }
        String[] parts = sb.toString().split(" ", 2);
        int status = Integer.parseInt(parts[0]);
        String type = parts.length > 1 ? parts[1] : "";

        StringBuilder body = new StringBuilder();
        if (status == 20) {
            int ch;
            while ((ch = in.read()) != -1) {
                body.append((char) ch);
            }
        }
        return new Reply(status, type, body.toString());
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
