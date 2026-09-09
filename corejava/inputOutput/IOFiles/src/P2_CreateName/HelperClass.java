package P2_CreateName;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.time.Instant;

public class HelperClass {

    public void printPathInfo(Path path){
        System.out.println("Path: " + path);
        System.out.println("File Name " + path.getFileName());
        System.out.println("Parent = " + path.getParent());
        Path absolutePath = path.toAbsolutePath();
        System.out.println("Absolute Path: " + absolutePath);
        System.out.println("Absolute Path Root: " + absolutePath.getRoot());
        System.out.println("Root: " + path.getRoot());
        System.out.println("isAbsolute " + path.isAbsolute());
        System.out.println("--------------Position of next file in tree------------------------");
        int i = 1;
        var it = path.toAbsolutePath().iterator();
        while(it.hasNext()){
            System.out.println(".".repeat(i++) + " " + it.next());
        }
        System.out.println("--------------Position of next file in tree - Part 2------------------------");
        int pathParts = absolutePath.getNameCount();
        for(int j = 0; i < pathParts; i++){
            System.out.println(".".repeat(j + 1) + " " + absolutePath.getName(j));
        }
        System.out.println("---------------------------------------------------------");
    }

    public void logStatement(Path path){
        try{
            Path parent = path.getParent();
            if(!Files.exists(path)){
//             Allows for creating of files or directores
                Files.createDirectories(parent);
            }
            Files.writeString(path, Instant.now() + ": Adding Input to Logger\n", StandardOpenOption.CREATE, StandardOpenOption.APPEND);
        }catch (IOException e){
            e.printStackTrace();
        }
    }

    public void printFileInfo(Path path){
        try{
            var atts = Files.readAttributes(path, "*");
            atts.entrySet().forEach(System.out::println);
            System.out.println(Files.probeContentType(path));
        }catch (IOException e){
            System.out.println("Could Not Get Extra Info On File");
        }
    }
}
