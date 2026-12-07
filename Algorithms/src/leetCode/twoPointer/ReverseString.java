package leetCode.twoPointer;

import java.util.Arrays;

public class ReverseString {

    public static void reverseString(char[] s){

        int i = 0;
        int j = 1;
        int midpoint = s.length / 2;

        while(i < s.length){
            int left = s[i];

            s[i] = s[s.length - j];
            s[s.length - j] = (char) left;

            if((i + 1) >= midpoint){
                    break;
                }

            i++;
            j++;
        }
    }

    public static void main(String[] args) {

        char[] stringR = {'h','e','l','l','o'};
        reverseString(stringR);
        System.out.println(stringR);
    }
}
