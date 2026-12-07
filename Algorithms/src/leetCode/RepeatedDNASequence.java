package leetCode;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class RepeatedDNASequence {

    public static List<String> findRepeatedDnaSequence(String s) {

        List<String> repeatingSequences = new ArrayList<>();
        HashMap<String, String> foundSequences = new HashMap<>();
        int sequenceMaxLength = 10;
        String firstSequence = "";

        if (s.length() < 10) {
            return List.of(new String[]{});
        }
        for (int i = 0; i < sequenceMaxLength; i++) {
            firstSequence += s.charAt(i);
        }

        foundSequences.put(firstSequence, firstSequence);

        StringBuilder nextSequence = new StringBuilder(firstSequence);

        for (int i = sequenceMaxLength; i < s.length(); i++) {
            nextSequence.deleteCharAt(0);
            nextSequence.append(s.charAt(i));

            String checkSequence = nextSequence.toString();
            if (foundSequences.containsKey(checkSequence)) {

                if(!repeatingSequences.contains(checkSequence)){
                    repeatingSequences.add(foundSequences.get(checkSequence));
                }
            }
            foundSequences.put(checkSequence, checkSequence);
        }

        return repeatingSequences;

    }

    public static void main(String[] args) {

        findRepeatedDnaSequence("AAAAACCCCCAAAAACCCCCCAAAAAGGGTTT");
        List<String> returned = findRepeatedDnaSequence("AAAAAAAAAAAAA");

        for (String a : returned) {
            System.out.println("Returned: " + a);
        }
    }
}
