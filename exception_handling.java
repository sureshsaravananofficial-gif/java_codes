import java.util.InputMismatchException;
import java.util.Scanner;

public class exception_handling {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            int a = sc.nextInt();
            System.out.println(a);
        } catch (Exception e) {
            System.out.println(e);
        }



        try{
            int a = 10/0;
            System.out.println(a);
        } catch (Exception e) {
            System.out.println(e);
        }

        try{
            int b = 20;
            System.out.println(b);
        } catch (InputMismatchException e) {
            System.out.println("something happen");
        }

    }


}
