package leetCode;

import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;

public class MissingNumber {

    public static int missingNumber(int[] nums){

        HashSet<Integer> values = new HashSet<>();

        for (int num : nums) {
            values.add(num);
            System.out.print(num + ", ");
        }

        int max = Collections.max(values);
        int[] newArray = new int[max];


        for(int i = 0; i < newArray.length; i++){
            newArray[i] = i;
        }

        for(int i = 0; i < newArray.length; i++){
            int currentNumber = newArray[i];
            System.out.print(currentNumber + ", ");
            if(!values.contains(currentNumber)){
                return currentNumber;
            }
        }
        return 0;
    }

    public static void main(String[] args) {
       int num =  missingNumber(new int[]{3,0,1});
       int num1 =  missingNumber(new int[]{0,1});
       int num2 =  missingNumber(new int[]{9,6,4,2,3,5,7,0,1});

        System.out.println(num + ", " + num1 + ", " + num2);
    }
}
