package gemini_lite;

public class Client {
    private static ClientEngine engine;

    public static void main(String[] args) {
        //expecting    gemini-lite://demo.svc.leastfixedpoint.nl/     ---->   HOST : demo.svc.leastfixedpoint.nl
        String url = args[0];
        String hostname;
        int port = 1958;
        String cut = "gemini-lite://";

        int index = url.indexOf(cut);
        if (index != -1) {
            String result = url.substring(cut.length()+ index);
            System.out.println(result);

            String cut2 = "/";
            int index2 = result.indexOf(cut2)+1;
            if (index2 != -1) {
                hostname = result.substring(0, index2 - cut2.length());
                System.out.println(hostname);
            }
        }
        try{
            engine.open(hostname, port, url);
        } catch (Exception e) {
            System.err.println(e.getMessage());}
    }

}
