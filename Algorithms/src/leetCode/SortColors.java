package leetCode;

import java.util.Arrays;

public class SortColors {

    /**
     * You have x amount of colours in an array
     * The colors can either be Red = 0, White = 1, Blue = 2
     * The colors are all random
     * Sort the array, so it is 0, 1, 2
     * @param nums
     */
    public static void sortColors(int[] nums) {
        int firstPointer = 0;
        int secondPointer = nums.length - 1;

        for(int i = 0; i < nums.length; i++){

            if(nums[firstPointer] > nums[secondPointer]){
                swapValues(nums, nums[firstPointer], nums[secondPointer], firstPointer, secondPointer);
            }

            if(i < nums.length - 1){
                int nextNumber = firstPointer + 1;

                if(nums[firstPointer] > nums[nextNumber]){
                    secondPointer--;
                }else{
                    firstPointer++;
                }
            }
        }
    }

    /**
     * Three Pointer Approach
     *
     * Pointer at 0, Pointer at -1, Pointer at Mid
     *
     * Start with pointer at mid, compare with pointer at left
     * if you see 0, swap items, increment left pointer by +1
     * if you see 2, swap items, decrement left pointer by -1
     * mid goes down to the left
     *
     *
     * @param nums
     */
    public static void bruteForceSortColors(int[] nums) {

        int leftPointer = 0;
        int midPointer = 0;
        int rightPointer = nums.length - 1;

        while(midPointer <= rightPointer){

            if(nums[midPointer] == 0){
                swapValuesBrute(nums, leftPointer, midPointer);
                leftPointer++;
                midPointer++;

            }else if(nums[midPointer] == 1){
                midPointer++;
            }else{
                swapValuesBrute(nums, rightPointer, midPointer);
                rightPointer--;
//                midPointer++; not needed
            }
        }
    }

    private static void swapValuesBrute(int[] nums, int changingPointer, int midPointer) {
        int middleValue = nums[midPointer]; int changingPointerValue = nums[changingPointer];
        nums[changingPointer] = middleValue;
        nums[midPointer] = changingPointerValue;
    }

    private static void swapValues(int[] nums, int firstNum, int secondNum,int firstPointer,int  secondPinter) {
        nums[firstPointer] = secondNum;
        nums[secondPinter] = firstNum;
    }


    private static boolean assumeFirstSorted(int firstPointer) {
        if(firstPointer != 0){
            return false;
        }
        return true;
    }

    private static boolean assumeEndSorted(int thirdPointer) {
        if(thirdPointer != 2){
            return false;
        }
        return true;
    }

    public static void main(String[] args) {

        int[] unsortedColors = {2,0,2,1,1,0};
//        int[] unsortedColors = {0,0,1,0,1,1};
        bruteForceSortColors(unsortedColors);
        Arrays.stream(unsortedColors).forEach(color -> System.out.print(color));

    }
}
