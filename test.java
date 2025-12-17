import java.util.*;

public class test{

    interface a{
        void display();
        void dis();
    }

    public static void main(String[] args) {
        a a1 = new a() {
            @Override
            public void display() {
                System.out.println("hello buddy");
            }
            public void dis(){
                System.out.println("hello whatsapp");
            }
        };



    }


}









