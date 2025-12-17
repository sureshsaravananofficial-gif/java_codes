public class object_class_exp {
    static class home{
        int bhk = 2;
        String construction_name = "sk Construction";
        String site_name = "race_course";
        int estimate = 2000000;
        int area  = 1200;
        boolean isLocked = true;

        void lock(){
            isLocked = true;
            System.out.println("door locked");
        }

        void unlock(){
            isLocked = false;
            System.out.println("door unlocked");
        }
    }

    static class home1{
        int bhk = 2;
        String construction_name = "rk Construction";
        String site_name = "race_course";
        int estimate = 2000000;
        int area  = 1500;
        boolean isLocked = true;

        void lock(){
            isLocked = true;
            System.out.println("door locked");
        }

        void unlock(){
            isLocked = false;
            System.out.println("door unlocked");
        }
    }

    public static void main(String[] args) {
        home h1 = new home();
        System.out.println(h1.area);
        System.out.println(h1.construction_name);

        home1 h2 = new home1();
        System.out.println(h2.area);
        System.out.println(h2.construction_name);

        h1.lock();
        h1.unlock();

        h2.lock();
        h2.unlock();
    }

}
