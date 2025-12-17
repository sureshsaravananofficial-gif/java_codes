// random generator a number and stop when number is generator 5

public class random_number {
    public static void main(String[] args){
        while (true){
            int num = (int) (Math.random() * 10 + 1);
            if(num == 5)
                break;
            System.out.println(num + " ");
            if(num % 4 == 0)
                System.out.println("Hi");
            continue;

        }
    }
}
