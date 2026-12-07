package leetCode;

import java.util.HashMap;

public class ContainsDuplicateII {

    public static void main(String[] args) {
      int[] k = new int[]{1,2,3,1};
      int[] l = new int[]{1,0,1,1};
      int[] m = new int[]{1,2,3,1,2,3};
      boolean isTrue =  containsNearbyDuplicate(m, 2);
        System.out.println("Returned: " + isTrue);

    }

    public static boolean containsNearbyDuplicate(int[] nums, int k){

        //check if there are any duplicates in the array
        //check if distance between the dupliates i and j is less than or equal to k
        HashMap<Integer, Integer> hashMappedArray = new HashMap<>();

        for(int i = 0; i < nums.length; i++){
            int currentNum = nums[i];

            if(hashMappedArray.containsKey(currentNum)){
                int key = hashMappedArray.get(currentNum);
                int check = Math.abs(i - key);
                if(k >= check){
                   return true;
                }
            }

            hashMappedArray.put(currentNum, i);

        }

        return false;
    }
}
