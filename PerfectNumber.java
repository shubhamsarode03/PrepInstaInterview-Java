// Perfect number is number whose sum of divisors is equal to number to number itself (excluding number from sum)

public class PerfectNumber {
    public static void main(String[] args){
        int n = 36;
        System.out.println(perfectNumber(n));
    }

    public static boolean perfectNumber(int n){
        int sum = 0;
        
        for(int i = 1; i* i<=n; i++){
            if(n %i == 0){
                sum += i;

                if(n/i != i && n/i != n){
                sum += n/i;
            }
            }
            
        }

        if(sum == n){
            return true;
        }else{
            return false;
        }
        
    }
}
    
