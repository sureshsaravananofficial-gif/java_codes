
public class Abstract {

    abstract static class nexon {
        public abstract void engineSound(); // Abstract method
        public abstract void ac_control();

    }
    static class base_model extends nexon {
        public void engineSound() {
            System.out.println("zzz.....");
        }
        public void ac_control(){
            System.out.println("ac on/off manual");
        }
    }
    static class top_model extends nexon{
        @Override
        public void engineSound() {
            System.out.println("xxx....");
        }

        @Override
        public void ac_control() {
            System.out.println("ac on/off automatic");
        }
    }
    public static void main(String[] args) {
        base_model d = new base_model();
        d.engineSound();  // Output: The dog says: bow wow
        d.ac_control();// Output: Zzz

        top_model T = new top_model();
        T.engineSound();
        T.ac_control();
    }
}