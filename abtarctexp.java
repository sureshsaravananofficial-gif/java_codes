public class abtarctexp {

    abstract static class nexon{
        abstract void wheels();
        abstract void ac_control();
    }

    static class nexonbase extends nexon{

        @Override
        void ac_control() {
            System.out.println("manual ac control");
        }

        @Override
        void wheels() {
            System.out.println("steel wheels");
        }
    }

    static class nexontop extends nexon{

        @Override
        void ac_control() {
            System.out.println("automatic ac control");
        }

        @Override
        void wheels() {
            System.out.println("allow wheels");
        }
    }

    public static void main(String[] args) {
        nexonbase b1 = new nexonbase();

        nexontop t1 = new nexontop();

        b1.ac_control();
        b1.wheels();

       t1.ac_control();
        t1.wheels();
    }

}
