public class LeapYear {
    public static void main(String[] args) {
        int year = 2000;
        System.out.println(isLeapYear(year));
    }

    public static boolean isLeapYear(int year){
        if(year%4 !=0 ){
            return false;
        }else if(  year % 100 !=0){
            return true;
        }else if(year % 400 == 0){
            return true;

        }else{
            return false;
        }
        
    }
}
