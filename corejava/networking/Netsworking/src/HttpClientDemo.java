import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.http.HttpClient;
import java.net.http.HttpHeaders;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class HttpClientDemo {

    public static void main(String[] args) throws Exception {

        StringBuilder apiResponse = new StringBuilder();
        //obtain client using the default setting
        HttpClient myHc = HttpClient.newHttpClient();

        //Create a request
        HttpRequest myReq = HttpRequest.newBuilder(new URI("https://openlibrary.org/search.json?q=Sherlock+Holmes")).build();

        //send request and get response. here, an input
        HttpResponse<InputStream> myResp = myHc.send(myReq, HttpResponse.BodyHandlers.ofInputStream());

        //Display response code and response method
        System.out.println("Response Code is: " + myResp.statusCode());
        System.out.println("Request method is: " + myReq.method());

        //Get headers from the response
        HttpHeaders hdrs = myResp.headers();

        //Get a map of the headers
        Map<String, List<String>> hdrMap = hdrs.map();
        Set<String> hdrField = hdrMap.keySet();

        System.out.println("\n Here is the header");

        //Display all header keys and values
        for(String k: hdrField){
            System.out.println("Key: " + k + " Value: " + hdrMap.get(k));
        }

        //Display the body
        System.out.println("\n Here is the body: ");

        InputStream input = myResp.body();
        int c;

        //Read and display the entire body
        while((c = input.read()) != -1){
            apiResponse.append((char) c);
//            System.out.print((char) c);
        }

        System.out.println(apiResponse.toString());
    }
}
