package leetCode;

import java.util.HashMap;

public class Pangram {

    public static boolean checkIfPangram(String sentence){

        HashMap<Integer, Character> englishLetters = new HashMap<>();
        int count = 0;

        for(int i = 0; i < sentence.length(); i++){

            Character currentChar = sentence.charAt(i);

            if(!englishLetters.containsValue(currentChar)){
                englishLetters.put(++count, currentChar);
            }
        }

       return englishLetters.containsKey(26);
    }


    public static void main(String[] args) {

        String sentence = "thequickbrownfoxjumpsoverthelazydog";
        System.out.println(checkIfPangram(sentence));
    }
}
