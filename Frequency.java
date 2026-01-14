public class Frequency {
    public static void main(String[] args) {
        String a = "aabbbcc";
        frquency((a));
        
    }

    public static void frquency(String a){
        char[] arr = a.toCharArray();
        for(int i = 0; i<=arr.length-1; i++){
            if(arr[i] == '\0'){
                continue;
            }
            int count = 1;
            for(int j =i+1; j<= arr.length-1; j++){
                if(arr[j]== '\0'){
                    continue;
                }
                    if(arr[i] == arr[j]){
                        count +=1;
                        arr[j] = '\0';
                    }
            }
            System.out.println("charecter "+ arr[i]+ " appears "+ count +" time" );
            arr[i] = '\0';
            
        }
    }
}
