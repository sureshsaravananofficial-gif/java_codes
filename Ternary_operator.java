import java.util.Scanner;

public class Ternary_operator {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int x = sc.nextInt();
        String ans = x % 2 == 0? "even" : "odd";
        System.out.println(ans);

    }
}
