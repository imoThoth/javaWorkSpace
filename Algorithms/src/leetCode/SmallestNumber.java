package leetCode;

public class SmallestNumber {

    public int solution(int[] A) {
        // Implement your solution here
        int smallestInt = 1;
        for(int i = 0; i < A.length; i++){
            if(A[i] == smallestInt){
                smallestInt++;
                i = 0;
            }
        }
        return smallestInt;
    }
}
