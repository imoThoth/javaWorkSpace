import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.util.Arrays;

public class SocketConnection {

    public static void main(String[] args) {

        int c;

        //create socket connected to internic.net on port 43
        try(Socket s = new Socket("whois.internic.net", 43)){

            //obtain input and output streams
            InputStream in = s.getInputStream();
            System.out.println("Input Stream: " + in.toString());
            OutputStream out = s.getOutputStream();
            System.out.println("Output Stream: " + out.toString());
            //construct a request string
            String str = (args.length == 0 ? "OraclePressBooks.com" : args[0]) + "\n";
            //convert to bytes
            byte buf[] = str.getBytes();
            System.out.println("Buffered String: " + Arrays.toString(buf));
            //sent request
            out.write(buf);

            //Read and display response
            while((c = in.read()) != -1){
                System.out.print((char) c);
            }


        }catch (IOException e){
            e.printStackTrace();
        }
    }
}
