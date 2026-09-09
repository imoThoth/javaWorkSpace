import java.util.Arrays;

public class Main {
    public static void main(String[] args) {

//        Array Declaration
        int[] integerArray = new int[10]; //fixed sized array
        double[] doubleArray = new double[10];
        String[] stringArray = {"1", "Hello"};
        char[] charArray;

        //insert into 7th element inside integer array
        integerArray[6] = 20;
        doubleArray[5] = 10;

        //prints 6th element of array
        System.out.println(doubleArray[5]);

        //Array initialiser
        int[] firstTen = {1, 2, 3, 4, 5, 7, 8, 9, 0, 10};
        int lengthOfArray = firstTen.length;
        int firstIndexInArray = firstTen[0];
        int lastIndexInArray = firstTen[lengthOfArray - 1];
        System.out.println("First Index " + firstIndexInArray + "\nLast Index: " + lastIndexInArray);

        //Loops
        int[] loopedArr;
        loopedArr = new int[5];

        for(int i = 0; i < loopedArr.length; i++){
            System.out.print(loopedArr[i]);
        }

        for(int i = 0; i < loopedArr.length; i++){
            loopedArr[i] = loopedArr.length - i;
        }
        System.out.println();
        for(int elements: loopedArr){
            System.out.print(elements);
        }
        System.out.println("\n " + loopedArr);

        System.out.println(Arrays.toString(loopedArr));

        Object stringObjects = stringArray;
        Object[] objectsArray = new Object[5];
        objectsArray[0] = "String Value";
        objectsArray[1] = loopedArr;
        objectsArray[2] = new StringBuilder("Hello");

    }
}