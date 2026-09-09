import com.mysql.cj.jdbc.MysqlDataSource;

import javax.swing.*;
import java.sql.Connection;
import java.sql.SQLException;

public class DatabaseConnectionP1 {
    private final static String CONN_STRING = "jdbc:mysql://localhost:3306/music";

    public static void main(String[] args) {

        String userName = JOptionPane.showInputDialog(null, "Enter DB Username");

        JPasswordField pf = new JPasswordField();
        int okCxl = JOptionPane.showConfirmDialog(null, pf, "Enter DB Password", JOptionPane.OK_CANCEL_OPTION);
        final char[] password = (okCxl == JOptionPane.OK_OPTION) ? pf.getPassword() : null;

        //Part 2 Connecting to Database... Newer version of connecting to database
        var dataSource = new MysqlDataSource();
        dataSource.setServerName("localhost");
        dataSource.setPort(3306);
        dataSource.setDatabaseName("music");
        dataSource.setURL(CONN_STRING);
        try(Connection connection = dataSource.getConnection(userName, String.valueOf(password))){
            System.out.println("Successfully Connected to database");
        }catch (SQLException e){
            new RuntimeException(e);
        }

        //Part 1 of connecting to Database
//        try(Connection connection = DriverManager.getConnection(CONN_STRING, userName, String.valueOf(password))){
//            System.out.println("Success!! Connection made to music database");
////            Arrays.fill(password.toCharArray(), ' ');
//        }catch (SQLException e){
//            System.out.println("Could Not Log In");
//            throw new RuntimeException(e);
//        }
    }

}