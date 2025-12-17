
public class OOPS_class {
    static class house{
        int bhk = 2;
        String site_name = "ck construction";
        int estimate = 2000000;
        String color = "orangeBule";
        boolean isLocked = true;

        void lock(){
            isLocked = true;
           System.out.println("door locked");
        }
        void unlock(){
            isLocked = false;
            System.out.println("door unlocked");
        }

        // get class
        int getEstimate(){       // also using float getBhk() we assign int but get a output as float

            return estimate;
        }


        // set class

         void setEstimate(int estimateValue) {

            estimate = estimateValue;
        }
    }
    public static void main(String[] args){

        house h1 = new house();
        house h2 = new house();

        System.out.println(h1.color);

        h2.color = "RedOrange";

        System.out.println(h2.color);

        System.out.println(h1.site_name);

        h1.unlock();

        System.out.println(h2.estimate);

        h2.setEstimate(3000000);

        System.out.println(h2.getEstimate());

        System.out.println(h2.bhk);

        System.out.println(h2.estimate);


    }
}