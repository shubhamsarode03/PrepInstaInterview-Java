public class Gcd {
    public static void main(String[] args) {
        int n1 = 36;
        int n2 = 60;
     
        System.out.println(gcd(n1, n2));
    }

    public static int gcd(int n1 , int n2){
        while(n1>0 && n2>0){
            if(n1> n2){
                n1 = n1% n2;
            }else{
                n2 = n2%n1;
            }
        }

        if(n1 == 0){
            return n2;
        }else{
            return n1;
        }
    }
    
    
}
