package P1_ReadWriteFileAndPath;

public class Main {
    public static void main(String[] args) {

        Part1IO part1IO = new Part1IO();
        Part2IO part2IO = new Part2IO();

        //only works when absolute path is used as the file name
        String fileName2 = "D:\\javaWorkspace\\aJavaBasics\\inputOutput\\IOFiles\\src\\resource\\tests.txt";
        String sampleText = "D:\\javaWorkspace\\aJavaBasics\\inputOutput\\IOFiles\\src\\resource\\sampleText.txt";
        String shortPath = "sample101.txt";

//        part2IO.useFile(shortPath);
        part2IO.usePath(shortPath);




//
//        part1IO.testRunFileGracefully(fileName2);
//        part1IO.testRunFileUsingPath(fileName2);
//
//        for(File f : File.listRoots()){
//            System.out.println(f);
//        }

        /**
         * Part 1
         * Exceptions commonly used with Files
         *
         */
//        part1IO.testFileTryWithResourcesBadData(null);
//        part1IO.testFileFinally();
//        part1IO.testFile();
//        part1IO.testFileGracefully();

//        part1IO.testRunFileGracefully(fileName);



    }


}