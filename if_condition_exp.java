import java.util.Scanner;

public class if_condition_exp {
    public static void main(String[] args){
       Scanner sc = new Scanner(System.in);

       int x = sc.nextInt();

       if (x > 0){
           System.out.println("it is a positive number");
       } else if (x < 0) {
           System.out.println("it is a negative number");
       }
       else{
           System.out.println("it is zero");
       }

    }
}
