package leetCode;

public class FIrstOccurenceInString {

    //Two strings, needle and haystack
    //return index of first occurence
    //when needle is inside the haystack
    public static int strStr(String haystack, String needle){

        //Create window
        int needleSize = needle.length();
        StringBuilder windowItem = new StringBuilder(needleSize);

        for(int i = 0; i < needleSize; i++){
            char currentHay = haystack.charAt(i);
            windowItem.append(currentHay);
        }

        if(haystack.contains(windowItem)){
            return 0;
        }

        for(int i = needleSize; i < haystack.length(); i++){

            int windowBarrier = i +  (needleSize - i);
            int j = i;
            while (j < windowBarrier){
                char currentHay = haystack.charAt(j);

            }

            windowItem.delete(0, windowItem.length() - 1);


        }

        return -1;
    }


    public static void main(String[] args) {

        String hayStack = "sadbutsad";
        String needle = "sad";

        int occurured = strStr(hayStack, needle);

        System.out.println(occurured);
    }
}
