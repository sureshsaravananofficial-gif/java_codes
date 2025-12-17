public class thread_join {

    static class a extends Thread{
        int j;
        public void run(){
            j = 50;
        }
    }

    public static void main(String[] args) {
        a a1 = new a();
        a1.start();
        try {
            a1.join();
        } catch (InterruptedException e) {
            System.out.println(e);
        }
        System.out.println(a1.j);
    }

}
// main function must be wait