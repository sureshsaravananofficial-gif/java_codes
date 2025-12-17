public class Threads {

    static class a extends Thread{
        public void run(){
            System.out.println("hey hello");
        }
    }

    static class b extends Thread{
        public void run(){
            System.out.println("hey whatsapp");
        }
    }

    public static void main(String[] args) {
        a a1 = new a();
        b b1 = new b();

        a1.start();
        b1.start();


    }

}
