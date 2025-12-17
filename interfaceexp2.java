public class interfaceexp2 {

    static class c1{
        void sound(){
            System.out.println("x");
        }
    }

    static class c2 extends c1{

    }

    static class c3 extends c1{
        void sound(){
            System.out.println("z");
        }
    }


    public static void main(String[] args) {
        c1 obj1 = new c1();
        c2 obj2 = new c2();
        c3 obj3 = new c3();


        obj1.sound();
        obj2.sound();
        obj3.sound();
    }


}
