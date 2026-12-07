package miscWebsite;

import java.util.Arrays;

public class HighestAndLowest {
    //create a new array store
    //skip through each iteration
    //Parse each string to a number
    //Put each number into an array
    //find the highest number in array, and store
    //find lowest number and store
    public static String highAndLow(String numbers) {

        String[] store = numbers.split("//s");
        System.out.println(Arrays.toString(store));


        return "throw towel";
    }



    public static void main(String[] args) {
	// write your code here
        System.out.println(highAndLow("25 78 47 20 90"));

        String a = "20";
        String b = "50";
    }
}
