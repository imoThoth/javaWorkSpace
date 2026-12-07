package leetCode;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class LongestSubstringWithKRepeatingChars {
    /**
     * Return the length of the longest substring
     * Only if the frequency of each character is greater than or equal to K
     * if no substring with frequency higher than k, return 0
     *
     * if substring does exist
     *
     * substring - contiguous sequence of characters in a string
     * @param s
     * @param k
     * @return
     */

    public static int longesSubStringArrayFixed(String s, int k){

        //turn string into a char array, so it is easier to deal with
        char[] charArray = s.toCharArray();
        //keep track of strings which have been repeated x times
        Map<Character, Integer> repeatedStringsTracker = new HashMap<>();
        //keep track of longestSubstring
        ArrayList<Character> longestSubstring = new ArrayList<>();
        //lenght of longest substring
        int maxSize = 0;
        //length when no new characters added
        int nonNewCharMaxSize = 0;

        if(charArray.length == 1){
            return 1;
        }

        if(k > charArray.length){
            return 0;
        }

        //Add first K character, to create a sliding window
        for(int i = 0; i < k; i++){

            //current value being used in array
            char currentValue = charArray[i];

            //if a value exist in substring, add it to repeatedStringTracker
            if(longestSubstring.contains(currentValue)){
                System.out.println("Current Charater: " + currentValue);
                //get the character
                int repeatedTimes = repeatedStringsTracker.get(currentValue) != null ? repeatedStringsTracker.get(currentValue) : 1;
                System.out.println("Character, " + currentValue + ", Repeated " + repeatedTimes + " Times");
                //stick character in tracker
                repeatedStringsTracker.put(currentValue, repeatedTimes + 1);
            }

            longestSubstring.add(currentValue);
        }


        if (longestSubstring.size() >= k) {
            for(int i = k; i < charArray.length; i++){

                //current value being used in array
                char currentValue = charArray[i];

                //check if value does not exist in array
                //if value does not exist, the max size is now the size of the current array
                //any time any value is added, it is no longer contiguous, we now need to store our current max size

//            if(!longestSubstring.contains(currentValue)){
//                maxSize = 0;
//            }

                //if a value exist in substring, add it to repeatedStringTracker
                if(longestSubstring.contains(currentValue)){
                    System.out.println("Current Charater: " + currentValue);
                    //get the character
                    int repeatedTimes = repeatedStringsTracker.get(currentValue) != null ? repeatedStringsTracker.get(currentValue) : 1;
                    System.out.println("Character, " + currentValue + ", Repeated " + repeatedTimes + " Times");
                    //stick character in tracker
                    repeatedStringsTracker.put(currentValue, repeatedTimes + 1);
                }

                longestSubstring.add(currentValue);
            }
        }

        for(Object val: repeatedStringsTracker.values()){
            if((int)val >= k){
                nonNewCharMaxSize += (int)val;
                System.out.println(nonNewCharMaxSize);
            }
        }

        if(nonNewCharMaxSize == 0){return nonNewCharMaxSize;}

        return Math.max(maxSize, nonNewCharMaxSize);
    }


    public static int longestSubString(String s, int k){

        Map<Character, Integer> checkedCharacters = new HashMap<>();

        List<Character> longestCharacters = new ArrayList<>();
        int longestAmount = 0;

        for(int i = 0; i < s.length(); i++){
            char checking = s.charAt(i);

            if(longestCharacters.contains(checking)){
                longestAmount++;
            }else{
                longestCharacters.add(checking);
                longestAmount++;
            }

        }

        if(longestCharacters.size() < k){
            return 0;
        }

        return longestAmount;
    }

    public static void main(String[] args) {

        longesSubStringArrayFixed("aaabbb", 3);
    }
}
