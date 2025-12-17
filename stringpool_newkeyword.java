public class stringpool_newkeyword {
    public static void main(String[] args){
        String s1 = "abc";
        String s2 ="abc";
        String s3 = new String("adc");

        if(s1 == s2){
            System.out.println("is equal");
        }else {
            System.out.println("is not equal");
        }


        if(s1.equals(s3)){
            System.out.println("is equal");
        }
        else {
            System.out.println("is not equal");
        }
    }
}
