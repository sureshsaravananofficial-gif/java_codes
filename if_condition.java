import java.util.Scanner;

public class if_condition {
    public static void main(String[] args){
       Scanner sc = new Scanner(System.in);

       String x = sc.nextLine();

       if (x.equals("rainny"))
       {
           System.out.println("take umberlla");
       }
       else if (x.equals("summer"))
       {
           System.out.println("wear sunglass");
       }
       else
       {
           System.out.println("lets go");
       }

    }
}
