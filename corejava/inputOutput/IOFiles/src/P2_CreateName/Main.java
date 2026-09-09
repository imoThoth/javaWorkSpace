package P2_CreateName;

import java.nio.file.Path;

public class Main {

    public static void main(String[] args) {

        HelperClass helperClass = new HelperClass();

        Path path = Path.of("D:\\javaWorkspace\\aJavaBasics\\inputOutput\\IOFiles\\src\\resource\\logger\\newLoggerFile.txt");
        Path relativePath = Path.of("relativeFile.txt");
//        helperClass.printPathInfo(path); helperClass.printPathInfo(relativePath);
        helperClass.logStatement(path);
        helperClass.printFileInfo(path);
    }
}
