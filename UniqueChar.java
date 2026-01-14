

public class UniqueChar {
    public static void main(String[] args) {
        String a = "swiss";
        uniqueChar(a);
    }

    public static void uniqueChar(String a){
        char[] arr = a.toCharArray();
        for(int i = 0; i< arr.length; i++){
            boolean repeated = false;
            if(arr[i]== '\0'){
                continue;
            }
            for(int j = i+1; j<arr.length; j++){
                if(arr[j]=='\0'){
                    continue;
                }
                if(arr[i]== arr[j]){
                    arr[j]= '\0';
                    repeated= true;

                    
                    
                }
            }
            if(repeated){
                arr[i]= '\0';
            }else{
                System.out.println(arr[i]);
            }

        }
     
    }
}
