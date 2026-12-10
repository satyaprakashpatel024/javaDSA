package recursion;

public class ReverseNumber {
    public static void main(String[] args) {
        int number = 12345;
        int reversedNumber = reverseNumber(number);
        System.out.println("Original Number: " + number);
        System.out.println("Reversed Number: " + reversedNumber);
    }

    public static int reverseNumber(int number) {
        return reverseHelper(number, 0);
    }

    static int reverseHelper(int num,int multiplyer){

        if (num<=0){
            return multiplyer;
        }
        multiplyer = ((multiplyer*10)+(num%10));
        num = num/10;
        return reverseHelper(num,multiplyer);
    }

}
