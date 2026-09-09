import java.net.InetAddress;
import java.net.UnknownHostException;

/**
 *  Used to capture/encapsulate both the numerical IP address and domain name for that address
 *  Can be used with the name of the IP host.
 *  InetAddress class hides the number inside?
 *  InetAddress can handle both IPv4 and IPv6
 */
public class InetAddressDemonstration {

    public static void main(String[] args) {

        try{
            InetAddress Address = InetAddress.getLocalHost();
            System.out.println("Get IP Address of computer: " + Address);

            Address = InetAddress.getByName("www.amazon.co.uk");
            System.out.println("Get Amazon IP Address using Name: " + Address);

            InetAddress sw[] = InetAddress.getAllByName("www.amazon.co.uk");
            for(InetAddress address : sw){
                System.out.println("Get All Amazon Inet Address" + address);
            }
        }catch (UnknownHostException e){
            e.printStackTrace();
        }


    }
}
