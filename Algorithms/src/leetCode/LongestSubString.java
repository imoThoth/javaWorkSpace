package leetCode;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class LongestSubString {

    public int logestSubString(String s, int k){

        ArrayList<Character> longestSubstring = new ArrayList<>();
        Map<Character, Integer> lengthOfChar = new HashMap<>();
        Map<Character, Integer> isGreaterThanK = new HashMap<>();


        int maxSize = 0;
        int totalMaxSize = 0;

        for(int i = 0; i < s.length(); i++){

            if(longestSubstring.contains(s.charAt(i))){
                addToHashMap(lengthOfChar, s.charAt(i), isGreaterThanK, k);
            }

            longestSubstring.add(s.charAt(i));

        }

        for (int value : isGreaterThanK.values()) {
            totalMaxSize += value; // Add each value to the sum
        }

        return totalMaxSize;

    }

    private void addToHashMap(Map<Character, Integer> lengthOfChar, Character a, Map<Character, Integer> isGreaterThanK ,int k) {

        if(lengthOfChar.containsKey(a)){
           int b =  lengthOfChar.get(a) + 1;
           lengthOfChar.replace(a, b);
        }

        if(lengthOfChar.get(a) >= k){
            if(isGreaterThanK.containsKey(a)){
                isGreaterThanK.replace(a,  lengthOfChar.get(a));
            }
            isGreaterThanK.put(a,  lengthOfChar.get(a));
        }
    }
}
