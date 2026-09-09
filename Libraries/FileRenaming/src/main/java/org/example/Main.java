package org.example;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) throws IOException {

        String file = "D:\\javaWorkspace\\Libraries\\FileRenaming\\src\\main\\resources\\dummy.txt";
        renameTxtToDat(file);
    }

    public static boolean renameTxtToDat(String filePath) throws IOException{

        Path originalPath = Path.of(filePath);

        if(!Files.exists(originalPath) || !filePath.endsWith(".txt")){
            throw new IllegalArgumentException(("File must exist and have a .txt extension"));
        }

        String newFileName = filePath.replaceFirst("\\.txt$", ".dat");
        Path newPath = Path.of(newFileName);

        Files.move(originalPath, newPath);

        return true;
    }
}