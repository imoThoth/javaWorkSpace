package leetCode;

import java.util.ArrayList;
import java.util.Arrays;

public class LongestSubstringWithoutRepeatingCharacters {

    public static int lengthOfLongestSubstring(String s){

        int lengthOfWord = 0;
        StringBuilder longestNonRepeating = new StringBuilder();
        int isLongestString = 0;
        //add the first word, as it is the longest non-repeating character
        //compare next word, to words in string
        //if next word exist, reset string builder using that letter
        //if next word not exist, increase length, add word
        for(int i = 0; i < s.length(); i++){
            
            char checkCharacter = s.charAt(i);
            boolean characterNotInStringBuilder = checkCharacterNotInStringBuilder(longestNonRepeating, checkCharacter);
            if(characterNotInStringBuilder){
                longestNonRepeating.append(s.charAt(i));
                System.out.println("Longest Non Repeating: " + longestNonRepeating);
            }else{
                //if checkCharacter is one block away, remove previous character
                //if checkCharacter is more than one block away, remove all
                removeSpecificCharacter(longestNonRepeating, checkCharacter);
                longestNonRepeating.append(s.charAt(i));
                }
         }

        if(lengthOfWord < longestNonRepeating.length()){
            lengthOfWord = longestNonRepeating.length();
        }

        return lengthOfWord;
    }

    public static void checkCharacterIsOneBlockAway(StringBuilder sb, char charToRemove){

    }

    public static void removeSpecificCharacter(StringBuilder sb, char charToRemove) {

        int check = 0;

            for (int i = 0; i < sb.length(); i++) {
                if (sb.charAt(i) == charToRemove) {
                    if(check >= 1){
                        sb.delete(0, sb.length());
                        return;
                    }else {
                        sb.deleteCharAt(i);
                        i--; // Adjust the index after removal
                    }

                }
                check++;
            }
    }

    private static boolean checkCharacterNotInStringBuilder(StringBuilder longestNonRepeating, char checkCharacter) {
        String notRepeating = longestNonRepeating.toString();
        for(int i = 0; i < notRepeating.length(); i++){
            if(notRepeating.charAt(i) == checkCharacter){
                return false;
            }
        }
        return true;
    }

    private static int slidingWindowLongestSubstring(String s){
        ArrayList<Character> longestSubstring = new ArrayList<>();
        int maxSize = 0;

        for(int i = 0; i < s.length(); i++){

            if(longestSubstring.contains(s.charAt(i))){
                int letter = longestSubstring.indexOf(s.charAt(i));
                longestSubstring.subList(0, letter + 1).clear();
            }

            longestSubstring.add(s.charAt(i));

            if(longestSubstring.size() > maxSize){
                maxSize = longestSubstring.size();
            }
        }

        return maxSize;
    }

    public static void main(String[] args) {

        String word = "ohvhjdml";
        int wordLength = slidingWindowLongestSubstring(word);
        System.out.println(wordLength);
    }
}
