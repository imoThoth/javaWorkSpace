import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class MainPsql {

    /**
     * If unable to connect to database, try to add database driver
     * @param args
     */
    public static void main(String[] args) {
        String jdbcUrl = "jdbc:postgresql://localhost:5432/music";
        String username = "postgres";
        String password = "Latimer1!";

        try{
            Connection connection = DriverManager.getConnection(jdbcUrl, username, password);
            System.out.println("Successfully Connected To Postgres Database");

            connection.close();

        }catch(SQLException e){
            System.out.println("Database Connection Error");
            e.getStackTrace();
        }

    }
}
