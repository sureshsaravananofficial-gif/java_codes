import java.util.Scanner;

public class Switchcase {
    public static void main(String[] args){
       Scanner sc = new Scanner(System.in);

       String Weather = sc.nextLine();

        switch (Weather) {
            case "rainny":
                System.out.println("take umberlla");
                break;
            case "summer":
                System.out.println("wear sunglass");
                break;
            default:
                System.out.println("lets go");
                break;
        }

    }
}
