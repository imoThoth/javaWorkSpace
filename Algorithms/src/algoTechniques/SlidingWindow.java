package algoTechniques;

/**
 *
 * When To Use - Finding SubArrays/SubStrings according to a set of conditions
 *               Moving through a data structure containing contiguous subset of elements
 *
 * Two Types of Sliding Window
 *
 *  Fixed Size Sliding Window
 *
 *  Variable Size Sliding Window
 *
 *
 */

// https://leetcode.com/problems/contains-duplicate-ii/description/?envType=problem-list-v2&envId=sliding-window

public class SlidingWindow {

    public static void main(String[] args) {

        //find the highest sum of 3 contiguous elements in the array
       int highestSum =  findMaxSumInSubArrayFixedSize(new int[]{2,1,4,5,1,3,2}, 3);

        System.out.println(highestSum);

    }

    private static int findMaxSumInSubArrayFixedSize(int[] arr, int k) {

        //max sum represents highest sum in array
        //window sum represents sum of current window
        int maxSum = 0, windowSum = 0;

        //We get the first k elements in the array, and calculate our current maxSum
        //K being the amount of elements in the subarray we want to calculate
        for(int i = 0; i < k; i++ ){
            windowSum += arr[i];
        }

        maxSum = windowSum;

        //Sliding The Window. We start the window where we left off after our first loop
        //The window sum is the total amount of nu
        for(int i = k; i < arr.length; i++){
            //P1, get number in current element - P2 get number no longer in our window
            //P2 ensures that our window is sliding, we update the sum by subtracting k element not in our window - the current k elements
            windowSum += arr[i] - arr[i - k];

            //compare the sum of our window to the max sum, and return the biggest
            maxSum = Math.max(windowSum, maxSum);
        }

        return maxSum;
    }

    private static int findMaxSumInSubArrayDynamicSize(int[] arr, int targetSum){
        //the min length will be returned, and will be equal to the targetSum
        //will use elvis operator to compare elements and return required
        int minLength = Integer.MAX_VALUE;
        int left = 0, windowSum = 0;

        for(int right = 0; right < arr.length; right++){
            windowSum+= arr[right]; //Add elements of the array as they are released from RHS

            //when the condition is met, shrink the window and see if there are better values
            while(windowSum >= targetSum){
                //add 1, as humans start counting from 1
                minLength = Math.min(minLength, right - left + 1);
                //remove the furthest left element from the array
                windowSum -= arr[left];
                //increase the window from the left
                //until condition is no longer met
                left++;
            }
        }

        if(minLength == Integer.MAX_VALUE){
            //there were no valid items
            return 0;
        }


        return minLength;
    }
}
