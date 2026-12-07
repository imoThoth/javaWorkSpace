package leetCode.twoPointer;

import java.util.Arrays;

public class MoveZeros {

    //what conditions am i moving the pointers
    //when both 0 move forward
    //when left 0 move forward
    //when left 0 and right 0, move forward
    //left not 0 and right 0,
    // and right not 0, swap, then move forward
    public static void moveZeroes3(int[] nums){

        int left = 0;
        int right = 1;

        while (right < nums.length){

            boolean isZero = nums[left] == 0;
            boolean isRightZero = nums[right] == 0;

            if(!isZero){
                left++;
                right++;
            }else{
                //and in right is 0, swap left and right, move right forward
                if(!isRightZero){
                    int holdSwap = nums[left];
                    nums[left] = nums[right];
                    nums[right] = holdSwap;
                    left++;
                    right++;
                }else{
                    //and in right not zero, move right and left forward
                    right++;
                }

            }
        }
    }

    //2 pointer
    //move zero to the end
    // move non zero to the front
    public static void moveZeroess(int[] nums){

        int left = 0;
        int right = 1;
        int arrayEnd = nums.length;

        while (right < arrayEnd){

            boolean isZero = nums[left] == 0;

            if(isZero){
                nums[left] = nums[right];
                nums[right] = 0;
                left++;
                right++;
            }else{
                right++;
            }
        }

    }

    public static void moveZeroes(int[] nums) {
        int left = 0;
        int right = 1;

        int endOfArray = nums.length;

        if(nums.length < 1){
            return;
        }

        while(right < endOfArray){

            boolean check = nums[right] != 0;

            if(check){
                int leftHolder = nums[left];
                nums[left] = nums[right];
                left++;
                nums[right] = leftHolder;
                right++;
            }else{
                right++;
            }

        }

    }

    public static void main(String[] args) {

        int[] nums = new int[]{0,1,0,3,12};
        int[] nums2 = new int[]{2, 1};
        int[] nums3 = new int[]{0, 0, 0, 0, 0, 1};
        moveZeroes3(nums);
        moveZeroes3(nums2);
        System.out.println(Arrays.toString(nums));
        System.out.println(Arrays.toString(nums2));

    }
}
