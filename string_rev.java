public class string_rev {
    public static void main(String[] args){
        String str = "hello";
        String rev = "";
        int i;

        for(i = str.length()-1; i>=0; i--){
            rev += str.charAt(i);
           //  System.out.println(rev);
        }
        System.out.println(rev);


    }
}
