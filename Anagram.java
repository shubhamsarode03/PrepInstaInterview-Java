public class Anagram{
    public static void main(String[] args) {
        String a = "bbaa";
        String b = "baba";
        System.out.println(anagram(a,b));
    }

    public static boolean anagram(String a, String b){
        char[] arr = b.toCharArray();
        if(a.length()!= b.length()){
            return false;
        }
        for(int i = 0; i< a.length(); i++){
            boolean found = false;
            for(int j = 0; j<arr.length; j++){
                
                if(arr[j] == '\0'){
                    continue;
                }
                if(arr[j]== a.charAt((i))){
                    arr[j] = '\0';
                    found = true;
                    break;
                }
            }
            if(!found){
                return false;
            }
        }
        return true;
        
    }
}