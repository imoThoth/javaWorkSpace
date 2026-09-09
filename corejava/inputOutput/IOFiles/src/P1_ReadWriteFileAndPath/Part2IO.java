package P1_ReadWriteFileAndPath;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class Part2IO {

    public void useFile(String fileName){

//        Creates new file and check if file exists
        File file = new File(fileName);
        boolean fileExists = file.exists();
        System.out.printf("File '%s' %s%n", fileName, fileExists ? "File Exists" : "Could not find file");

        //Check if file exists, and delete the file
        //Reusing the contents of fileExists, return inverse of boolean operation
        if(fileExists){
            System.out.println("Deleting File: " + fileName);
            fileExists = !file.delete();
        }

        //if file does not exist create new files
        //catch exceptions
        if(!fileExists){
            try {
                file.createNewFile();
            } catch (IOException e) {
                System.out.println("Something went wrong");
            }
            System.out.println("Created File: " + fileName);
            if(file.canWrite()){
                System.out.println("Write file here");
            }
        }
    }

    /**
     * Create and Delete files using the Path object
     * Methods also shows writing and reading to a file
     * @param fileName
     */
    public void usePath(String fileName){

//        Creates new file and check if file exists
        Path path = Path.of(fileName);
        boolean fileExists = Files.exists(path);
        System.out.printf("File '%s' %s%n", fileName, fileExists ? "File Exists" : "Could not find file");

        //Check if file exists, and delete the file
        //Reusing the contents of fileExists
        if(fileExists){
            System.out.println("Deleting File: " + fileName);

            try{
               Files.delete(path);
               fileExists = false;
            }catch(IOException e){
                e.printStackTrace();
            }
        }

        //if file does not exist create new files
        //catch exceptions
        if(!fileExists){
            try {
                Files.createFile(path);
                System.out.println("Created File: " + fileName);
                //Allows for writing text straight to a file path
                if(Files.isWritable(path)){
                    System.out.println("Write file here");
                    Files.writeString(path, "Here is to prove, the manual way may sometimes be easier" );
                }
                System.out.println("-----------I CAN READ LINES TO--------------------------");
                Files.readAllLines(path).forEach(System.out::println);
            } catch (IOException e) {
                System.out.println("Something went wrong");
            }
        }
    }
}
