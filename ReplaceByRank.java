import java.util.Arrays;
public class ReplaceByRank{
    public static void main(String[] args) {
        int[] arr = {40,10,20,30, 40};
        replaceByRank(arr);
        
        
    }

    public static void replaceByRank(int[] arr){
        
        int[] newArr = arr.clone();
        Arrays.sort(newArr);
       for(int i = 0; i<arr.length; i++){
        for(int j = 0; j< newArr.length; j++){
            if(arr[i] == newArr[j]){
                arr[i]= j+1;
                break;

            }
        }
       }
       System.out.println(Arrays.toString(arr));
       
    }
}