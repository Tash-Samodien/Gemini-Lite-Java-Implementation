package gemini_lite;


import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;

public class Request {
    private final String url;
    public Request(String url) {
        this.url = url;
    }
    public String getUrl() {
        return url;
    }

    public void send(OutputStream out) throws IOException {
        String line = url + "\r\n";
        out.write(line.getBytes(StandardCharsets.UTF_8));
        out.flush();
    }

    public static Request parse(InputStream in) throws IOException {
        StringBuilder sb = new StringBuilder();
        int prev = -1, c;
        while ((c = in.read()) != -1) {
            if (prev == '\r' && c == '\n') {
                break;
            }
            if (c != '\r') {
                sb.append((char) c);
            }
            prev = c;
        }
        return new Request(sb.toString());
    }
}
