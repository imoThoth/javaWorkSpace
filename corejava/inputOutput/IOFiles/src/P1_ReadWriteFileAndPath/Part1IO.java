package P1_ReadWriteFileAndPath;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

public class Part1IO {

    private String fileName = "TestingFile.csv";

    /**
     * Tries to read file contents but fails due to exception
     */
    public void testFile(){
        Path path = Paths.get(fileName);
        try{
            List<String> lines = Files.readAllLines(path);
            System.out.println("Could Perform Lines");
        }catch (IOException iOException){
            throw new RuntimeException();
        }
        System.out.println("File Exist and is  a resource");
    }

    /**
     * try with resources can be used without finally block
     * all resources are automatically closed or if an exception occurs
     */
    public void testFileTryWithResources(){
        try(FileReader reader = new FileReader(fileName)) {

        } catch (FileNotFoundException e) {
            System.out.println("File '" + fileName + "' does not exist");
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
//        FileWriter writer = new FileWriter("New" + fileName);
    }

    /**
     * try with resources can be used without finally block
     * all resources are automatically closed or if an exception occurs
     */
    public void testFileTryWithResourcesBadData(String fileName){
        try(FileReader reader = new FileReader(fileName)) {

        } catch (FileNotFoundException e) {
            System.out.println("File '" + fileName + "' does not exist");
            throw new RuntimeException(e);

        } catch(NullPointerException | IllegalArgumentException e){
            System.out.println("User Entered Bad Data");
        }catch (IOException e) {
            throw new RuntimeException(e);
        }
//        FileWriter writer = new FileWriter("New" + fileName);
    }

    /**
     * Tries to read file content and when exception occurs prints warning in finally block
     */
    public void testFileFinally(){
        Path path = Paths.get(fileName);
        try{
            List<String> lines = Files.readAllLines(path);
            System.out.println("Could Perform Lines");
        }catch (IOException iOException){
            throw new RuntimeException();
        }finally {
            System.out.println("Run this if file does not exist");
        }
        System.out.println("File Exist and is  a resource");
    }

    /**
     * Checks if the file exist, and if it doesn't, prints a warning to user
     */
    public void testFileGracefully(){
        File file = new File(fileName);
        if(!file.exists()){
            System.out.println("Cannot Run File");
            return;
        }
    }

    /**
     * Running a file by opening its location
     */
    public void testRunFileGracefully(String location) {
        File file = new File(location);
        if (!file.exists()) {
            System.out.println("Cannot Run File");
            return;
        }
        System.out.println("Running File using File object");
    }

    /**
     * Running a file using path
     */
    public void testRunFileUsingPath(String urlPath){
        Path path = Paths.get(urlPath);
        if(!Files.exists(path)){
            System.out.println("I cannot run this file");
        };
        System.out.println("Running File Using Path Object ");
    }
}
