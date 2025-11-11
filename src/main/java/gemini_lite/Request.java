package gemini_lite;


import java.io.IOException;
import java.io.InputStream;

public class Request {
    private final String url;
    public Request(String url) {
        this.url = url;
    }
    public String getUrl() {
        return url;
    }

    public static Request parse(InputStream in) throws IOException {
        StringBuilder sb = new StringBuilder();
        int c;
        while ((c = in.read()) != -1) {
            if (c == '\n') {
                break;
            }
            if (c != '\r') {
                break;
            }
            sb.append((char) c);
        }
        return new Request(sb.toString());
    }
}
