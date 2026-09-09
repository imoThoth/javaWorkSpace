import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;

import java.net.URL;
import java.net.URLConnection;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class URLDemo {

    public static void main(String[] args) throws IOException {

        URL hp = new URL("https://openlibrary.org/search.json?q=bramstoker");

        createHttpURLConnection(hp);
        createURLConnection(hp);
        getURLProtocolAndProperties(hp);
    }

    private static void createURLConnection(URL hp) throws IOException {

        int c;
        URLConnection hpCon = hp.openConnection();

        //get date
        long d = hpCon.getDate();
        if(d == 0){
            System.out.println("No Date Information Available");
        }else{
            System.out.println("Date: " + new Date(d));
        }

        //get Content Type
        System.out.println("Content Type: " + hpCon.getContentType());

        //get Expiration Date
        d = hpCon.getExpiration();
        if(d == 0){
            System.out.println("No expiration date available");
        }else{
            System.out.println("Expires: " + new Date(d));
        }

        //Last Modified Date
        d = hpCon.getLastModified();;
        if(d == 0){
            System.out.println("No last modified information");
        }else{
            System.out.println("Last Modifed at: " + new Date(d));
        }

        //Get Content Length
        long len = hpCon.getContentLengthLong();
        if(len == -1){
            System.out.println("Content length unavailable");
        }else{
            System.out.println("Content-Length: " + len);
        }

        if(len != 0){
            System.out.println("==== Content ====");
            InputStream input = hpCon.getInputStream();

            while((c = input.read()) != -1){
                System.out.print((char) c);
            }
            input.close();
        }else {
            System.out.println("No Content Available");
        }

        System.out.println("\n");
    }

    private static void getURLProtocolAndProperties(URL hp) {

        System.out.println("Protocol: " + hp.getProtocol());
        System.out.println("Port: " + hp.getPort());

        System.out.println("Host: " + hp.getHost());
        System.out.println("File: " + hp.getFile());
        System.out.println("External Form: " + hp.toExternalForm());

        System.out.println("\n");
    }

    private static void createHttpURLConnection(URL hp) throws IOException {
        HttpURLConnection hpConnection = (HttpURLConnection) hp.openConnection();

        //Display Request method
        System.out.println("Request method is " + hpConnection.getRequestMethod());

        //Display Response code
        System.out.println("Response message is " + hpConnection.getResponseMessage());

        //Get list of header fields and a set of header keys
        Map<String, List<String>> hdrMap = hpConnection.getHeaderFields();
        Set<String> hdrField = hdrMap.keySet();

        System.out.println("\n Here is the header");

        for(String k: hdrField){
            System.out.println("Key: " + k + " Value: " + hdrMap.get(k));
        }

        System.out.println("\n");
    }
}
