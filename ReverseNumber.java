public class ReverseNumber{
    public static void main(String[] args){
        int n = 77650;
        System.out.println("Reverse Number: " + reverseNumber(n));
    }

    public static int  reverseNumber(int n){
        int reverseNumber = 0;
        while(n>0){
            int lastDigit = n%10;
            n = n/10;
            reverseNumber = reverseNumber*10 +lastDigit;


        }
        return reverseNumber;
    }
}