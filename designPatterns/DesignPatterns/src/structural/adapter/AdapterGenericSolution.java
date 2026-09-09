package structural.adapter;

/**
 * The Logger Problem.
 * We are converting to a new logger api
 * Create an structural.adapter to allow the new logger api to work with the old
 */

interface InHouseLoggerInterface {

    String warn(String text);
    String error(String text);
    String print(String text);
}

class BasicLoggerImpl implements InHouseLoggerInterface {

    @Override
    public String warn(String text) {
        return text;
    }

    @Override
    public String error(String text) {
        return text;
    }

    @Override
    public String print(String text) {
        return text;
    }
}

interface AdvancedLoggerInterface{

    void setWarn(StringBuilder warningText);
    void setInfo(StringBuilder informationText);
    void setError(StringBuilder errorText);

    int getWarn();
    int getInfo();
    int getError();
}

class BasicToAdvancedLoggerAdapter implements AdvancedLoggerInterface{

    private final InHouseLoggerInterface basicLogger;
    private int error;
    private int warn;
    private int info;

    public BasicToAdvancedLoggerAdapter(InHouseLoggerInterface basicLoggerAdapter){
        this.basicLogger = basicLoggerAdapter;
        setLevels();
    }

    private void setLevels(){
        setWarn(new StringBuilder(basicLogger.warn("Warning")));
        setError(new StringBuilder(basicLogger.error("Error: Cannot Continue")));

    }


    @Override
    public void setWarn(StringBuilder warningText) {
        if(!warningText.isEmpty()){
            warn = 5;
        }
    }

    @Override
    public void setInfo(StringBuilder informationText) {
        if(!informationText.isEmpty()){
            info = 1;
        }
    }

    @Override
    public void setError(StringBuilder errorText) {
        if(!errorText.isEmpty()){
            error = 10;
        }
    }

    @Override
    public int getWarn() {
        return warn;
    }

    @Override
    public int getInfo() {
        return info;
    }

    @Override
    public int getError() {
        return error;
    }
}


public class AdapterGenericSolution {

    public static void main(String[] args) {

        BasicLoggerImpl logger = new BasicLoggerImpl();
        logger.error("Application Received Error");
        logger.warn("Application Received Warning");
        logger.print("Application");

        BasicToAdvancedLoggerAdapter advancedLogger = new BasicToAdvancedLoggerAdapter(logger);
        System.out.println(advancedLogger.getWarn());;
        System.out.println(advancedLogger.getInfo());
        advancedLogger.setInfo(new StringBuilder("Setting Info"));
        System.out.println(advancedLogger.getInfo());
    }
}
