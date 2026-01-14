public class Palindrome {
    public static void main(String[] args) {
        String  a = "noona";
        System.out.println(palindrome(a));
    }

    public static boolean palindrome(String a){
        
        for(int i =0; i<= a.length()/2; i++){
            boolean found = false;
            if(a.charAt(i) == a.charAt(a.length()-(i+1))){
                found = true;
            }
            if(!found){
                return false;
            }
        }
        return true;
    }
}
