import java.util.Scanner;

public class Realtional_operator {
    public static void main(String[] args){
      Scanner sc = new Scanner(System.in);
        System.out.println("enter a value of x");
      int a  = sc.nextInt();
        System.out.println("enter a value of y");
      int b = sc.nextInt();

      // is equal
        System.out.println(a == b);

        // greater than
        System.out.println(a > b);

        //less than
        System.out.println(a < b);

        //greater than equal
        System.out.println(a >= b);

        // less than equal
        System.out.println(a <= b);

        //not equal
        System.out.println(a != b);
    }

}
