package leetCode;

public class containerWithMostWater {

    public static int maxArea(int[] height){

        int nearPointer = 0;
        int farPointer = height.length - 1;
        int maxResult = 0;
        int midPoint = height.length / 2;

        for(int i = 0; i <= height.length; i++){

            //calculate the end points, width * height
            //width is the difference between both endpoints/pointers
            //height is the smallest endpoint between both pointers
            int currentHeight = Math.min(height[nearPointer], height[farPointer]);
            int currentWidth = farPointer - nearPointer;
            int result = currentWidth * currentHeight;

            //
            if(result > maxResult){
                maxResult = result;
            }

            if(height[farPointer] > height[nearPointer]){
                nearPointer++;
            } else if (height[farPointer] < height[nearPointer]) {
                farPointer--;
            } else if (height[farPointer] == height[nearPointer]) {
                nearPointer++;
                farPointer--;
            }
            
            if(nearPointer > farPointer){
                break;
            }
        }

        return maxResult;
    }

    public static void main(String[] args) {

        System.out.println(maxArea(new int[]{1,3,2,5,25,24,5}));

        System.out.println(maxArea(new int[]{8, 7, 1, 2}));
    }
}
