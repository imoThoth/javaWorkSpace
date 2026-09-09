package behavioural.template;

/**
 * Allow class to connect and enter different databases, irregardless database driver
 */

abstract class ConnectionTemplate{

    public final void run(){
        setDBDriver();
        setCredentials();
        connect();
        setData();
        insert();
        close();
        destroy();
    }

    public abstract void setDBDriver();
    public abstract void setCredentials();
    public void connect(){
        System.out.println("Setting Connection....");
    }
    public void prepareStatement(){
        System.out.println("Preparing Statement...");
    }
    public abstract void setData();
    public void insert(){
        System.out.println("Inserting Statment into Database....");
    }
    public void close(){
        System.out.println("Closing Connection");
    }
    public void destroy(){
        System.out.println("Preparing Objects For Garbage Collection");
    }
}

class MySQLCSVCon extends ConnectionTemplate{

    @Override
    public void setDBDriver() {
        System.out.println("Setting MYSQL DB DRIVERS");
    }

    @Override
    public void setCredentials() {
        System.out.println("Setting Credentials for MYSQL DRIVERS");
    }

    @Override
    public void setData() {
        System.out.println("Setting up data from CSV file");
    }
}

class MyPSQLCSVCon extends ConnectionTemplate{

    @Override
    public void setDBDriver() {
        System.out.println("Setting MYPSQL DB DRIVERS");
    }

    @Override
    public void setCredentials() {
        System.out.println("Setting Credentials for MYPSQL DRIVERS");
    }

    @Override
    public void setData() {
        System.out.println("Setting up data from CSV file");
    }
}

public class Template {

    public static void main(String[] args) {
        System.out.println("For MYSQL....");
        ConnectionTemplate template = new MySQLCSVCon();
        template.run();
        System.out.println("For PSQL...");
        template = new MyPSQLCSVCon();
        template.run();
    }
}
