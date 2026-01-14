public class RemoveSubString{
    public static void main(String[] args) {
        String a = "daabcbaabcbc";
        String part = "abc";
        System.out.println(removeSubString(a, part));
    }
    public static String removeSubString(String a, String part){
        StringBuilder sb = new StringBuilder();
        int m = part.length();
        for(int i = 0; i<a.length(); i++){
            sb.append(a.charAt(i));
            if(sb.length() >= m){
                String sub = sb.substring(sb.length()-m);
                if(sub.equals(part)){
                    sb.setLength(sb.length()-m);
                }
            }
        }
        return sb.toString();
    }

}
    
