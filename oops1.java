public class oops1 {

    public static void lock(){
        System.out.println("door locked");
    }

    static class car{
        String car_model = "bmw";
    }


    public static void main(String[] args) {

        System.out.println("hello world");
        int [] arr = new int[3];
        arr[0] = 76;
        System.out.println(arr[0]);

        lock();

        car c1 = new car();
    }







}
