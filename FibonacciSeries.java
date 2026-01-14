

public class FibonacciSeries {
    public static void main(String[] args) {
        int n = 10;
       

        fib(n);
    }

    
// optimal solution

    public static void fib(int n){
        int a = 0;
        int b = 1;
        int nextNumber;
        System.out.println(a + "\n" + b);
        for(int i = 2; i< n; i++){
            nextNumber = a+b;
            a = b;
            b= nextNumber;
            System.out.println((nextNumber));
        }
    }

}
