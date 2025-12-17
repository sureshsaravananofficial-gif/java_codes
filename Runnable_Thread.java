public class Runnable_Thread {

    static class a implements Runnable{
        public void run(){
            System.out.println("hey hello");
        }
    }

    static class b implements Runnable{
        public void run(){
            System.out.println("hello whatsapp");
        }
    }

    public static void main(String[] args) {
        a a1 = new a();
        Runnable b1 = new b();

        Thread t1 = new Thread(a1);
        t1.start();
        Thread t2 = new Thread(b1);
        t2.start();
    }


}
