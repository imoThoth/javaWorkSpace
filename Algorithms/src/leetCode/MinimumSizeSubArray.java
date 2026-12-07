package leetCode;

public class MinimumSizeSubArray {



    public static int minSubArrayLength(int[] arr, int targetSum){

        int indexCount = 0;
        int windowSize = 0;
        int minSubArray = Integer.MAX_VALUE;

        for(int i = 0; i < arr.length; i++){

            windowSize += arr[i];

            while(windowSize >= targetSum){
                minSubArray = Math.min(minSubArray, (i - indexCount) + 1); //adding +1 since .length starts from 1 not 0
                windowSize -= arr[indexCount];
                indexCount++;
            }

        }

        minSubArray = (minSubArray == Integer.MAX_VALUE) ? 0 : minSubArray;

        return minSubArray;
    }

    public static void main(String[] args) {

        System.out.println(minSubArrayLength(new int[]{2,3,1,2,4,3}, 7));
        System.out.println(minSubArrayLength(new int[]{1,4,4}, 4));
        System.out.println(minSubArrayLength(new int[]{1,1,1,1,1,1,1,1}, 11));

    }


}
