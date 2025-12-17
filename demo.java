import java.sql.SQLOutput;

public class demo {
    String name;
    demo(String n){
        name=n;
    }
    public static void main (String[]args){
        demo a = new demo("java");
        System.out.println(a.name);
    }
}
