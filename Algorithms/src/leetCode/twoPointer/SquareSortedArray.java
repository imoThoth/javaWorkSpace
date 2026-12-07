package leetCode.twoPointer;

import java.util.Arrays;

//nums sorted in increasing order
// return nums in increasing order
// Answr must be On

public class SquareSortedArray {

    //Given an integer array nums sorted in non-decreasing order,
    //return an array of the squares of each number sorted in non-decreasing order.
    public static int[] sortedSquared(int[] nums){

        int[] squaredNumsArray = new int[nums.length];
        int squaredNumsArrayLength = squaredNumsArray.length - 1;
        int leftSide = 0;
        int rightSide = nums.length - 1;

        while (leftSide <= rightSide){

            boolean isBigger = Math.abs(nums[leftSide])  > Math.abs(nums[rightSide]);

            if(isBigger){
                squaredNumsArray[squaredNumsArrayLength] = Math.abs(nums[leftSide]);
                leftSide++;
                squaredNumsArrayLength--;
            }else{
                squaredNumsArray[squaredNumsArrayLength] = Math.abs(nums[rightSide]);
                rightSide--;
                squaredNumsArrayLength--;
            }
        }

        for(int i = 0; i < squaredNumsArray.length; i++){
            squaredNumsArray[i] = squaredNumsArray[i] * squaredNumsArray[i];
        }

        return squaredNumsArray;
    }

    public static void main(String[] args) {

        System.out.println(Arrays.toString(sortedSquared(new int[]{-7, -3, 2, 3, 11})));
        System.out.println(Arrays.toString(sortedSquared(new int[]{-5,-3,-2,-1})));

    }
}
