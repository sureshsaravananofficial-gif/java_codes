public class string_methods {
    public static void main(String[] args){
        String s ="HELLO";
        String s1 = "hello";
        String s2 = "world";

        // chatAt method

        System.out.println(s.charAt(3));

        // length method

        System.out.println(s.length());

        // indexOf

        System.out.println(s.indexOf("E"));
        System.out.println(s.indexOf("LL"));
        System.out.println(s.indexOf("wor"));

        // equals
        System.out.println(s1 == s2);
        System.out.println(s1.equals(s2));

        //contains
        System.out.println(s1.contains("ello"));
        System.out.println(s1.contains("ery"));

        // toLowercase
        System.out.println(s.toLowerCase());

        // toUppercsae
        System.out.println(s2.toUpperCase());

        System.out.println(s1);

        // replace
        String str = "i love program ";
      //  String str = "i love program i hate program";
        String str1 = (str.replace("program", "java"));
        System.out.println(str);
        System.out.println(str1);

        // substring

        System.out.println(str.substring(5));
        System.out.println(str.substring(5 , 8));         // index could be -1 (5, 8) it take 5 - 7

        // string concatenation

        System.out.println(s1 + " " + s2); // add two string values

        int x = 20;
        System.out.println(s1 + " " + x);  // add primitive and primitive datatypes


    }
}
