import com.mysql.cj.jdbc.MysqlDataSource;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Properties;

public class Main {

    public static void main(String[] args) {

        Properties props = new Properties();

        try{
            props.load(Files.newInputStream(Path.of("D:\\javaWorkspace\\aJavaBasics\\Databases\\Databases\\src\\music.properties"), StandardOpenOption.READ));
        }catch (IOException e){
            throw new RuntimeException(e);
        }

        String query = "SELECT * FROM music.artists";
        String albumName = "Tapestry";
        String albumQuery1 = "SELECT * FROM music.albumview WHERE album_name='%s'".formatted(albumName);
//        String albumQuery = "SELECT * FROM music.albumview  WHERE album_name=Tapestry";

        var dataSource = new MysqlDataSource();
        dataSource.setServerName(props.getProperty("serverName"));
        dataSource.setPort(Integer.parseInt(props.getProperty("port")));
        dataSource.setDatabaseName(props.getProperty("databaseName"));
        dataSource.setPassword(props.getProperty("password"));

        try(var connection = dataSource.getConnection(props.getProperty("user"), System.getenv("MYSQL_PASS"));
            Statement statement = connection.createStatement();
        ){
            System.out.println("Connection Success");
            System.out.println("Getting Artist Name");
            ResultSet rs = statement.executeQuery(query);
            ResultSet rs2 = statement.executeQuery(albumQuery1);

            System.out.println("-----------------------------------Printing MetaData------------------------------------------");
            var meta = rs2.getMetaData();
            for(int i = 1;  i < meta.getColumnCount(); i++){
                System.out.printf("%d %s %s %n",
                        i, meta.getColumnName(i), meta.getColumnTypeName(i));
            }


//                while(rs.next()){
//                    System.out.printf("%d %s %n", rs.getInt(1),
//                            rs.getString("artist_name"));
//                }

                System.out.println("-----------------------------------Formating Query------------------------------------------");
                while (rs2.next()){
                    for(int i = 1; i < meta.getColumnCount(); i++){
                        System.out.printf("%-5s", rs2.getString(i));
                    }
                }

                System.out.println("-----------------------------------Second Query------------------------------------------");
                while(rs2.next()){
                    System.out.printf("%d %s %s %n",
                            rs2.getInt("track_number"),
                            rs2.getString("artist_name"),
                            rs2.getString("song_title"));
                }




        }catch (SQLException e){
            throw new RuntimeException(e);
        }
    }
}
