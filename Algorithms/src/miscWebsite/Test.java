package miscWebsite;

public class Test {

    public static int getOpposite(int number) {
        int x = number * -1;
        return x;
    }

    public static int reverse(int number) {

        String numString = Integer.toString(number);
        String a = "";

        for(int i = numString.length() -1 ; i >= 0; i--){
           a += (String.valueOf(numString.charAt(i)));
        }
        return Integer.valueOf(a.toString());
    }

    public static void main(String[] args) {

        int number = 12345;
        int reversedNumber = reverse(number);
        System.out.println(reversedNumber);

        int number1 = 10;
        int negativeNumber = getOpposite(number1);
        System.out.println("Original number: " + number1);
        System.out.println("Negative number: " + negativeNumber);

    }
}
