package creational.factoryMethod;
/**
 * Create a factory method for an XML pojo
 * the pojo will take three XML contents, which have different tags
 * Create an object which can, show orders, show order feedback ,error orders, response
 */

interface XMLParser {
    public String parse();
}

class ErrorXMLParser implements XMLParser{

    @Override
    public String parse() {
        System.out.println("Parsing Error XML.....");
        return "Generic XML ERROR MESSAGE";
    }
}

class OrderXMLParser implements XMLParser{

    @Override
    public String parse() {
        System.out.println("Parsing Received Order XML...");
        return "Generic XML Order Confirmation Message";
    }
}

class FeedbackXMLParser implements XMLParser{

    @Override
    public String parse() {
        System.out.println("Parsing Feedback XML Parser");
        return "Generic XML Feedback Message";
    }
}

class ResponseXMLParser implements XMLParser{

    @Override
    public String parse() {
        System.out.println("Parsing Response XML Parser...");
        return "Genreic XML Response Message";
    }
}

abstract class DisplayService{
    public abstract XMLParser createXMLParser();

    public void showXMLContent(){
        XMLParser xmlParser = createXMLParser();
        String msg = xmlParser.parse();
        System.out.println(msg);
    }
}

class ErrorXml extends DisplayService{

    @Override
    public XMLParser createXMLParser() {
        return new ErrorXMLParser();
    }
}

class OrderXml extends DisplayService{

    @Override
    public XMLParser createXMLParser(){
        return new OrderXMLParser();
    }
}

class ResponseXml extends DisplayService{
    @Override
    public XMLParser createXMLParser(){
        return new ResponseXMLParser();
    }
}

class FeedbackXml extends DisplayService{
    @Override
    public XMLParser createXMLParser(){
        return new FeedbackXMLParser();
    }
}


public class XMLParserSolution {
    public static void main(String[] args) {
        DisplayService errorDisplay = new ErrorXml();
        errorDisplay.createXMLParser();
        errorDisplay.showXMLContent();

        DisplayService feedbackDisplay = new FeedbackXml();
        feedbackDisplay.showXMLContent();

        DisplayService orderDisplay = new OrderXml();
        orderDisplay.showXMLContent();

        DisplayService responseDisplay = new ResponseXml();
        responseDisplay.showXMLContent();


    }
}
