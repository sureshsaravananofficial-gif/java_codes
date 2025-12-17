import java.util.Scanner;

public class logical_or_operator {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int age = sc.nextInt();
        String citizenship = sc.next();

        if (age >=18 || citizenship.equals("indian")){ // logical short circuit logical or using single | symbol
            System.out.println("your eligible");
        }
        else {
            System.out.println("your are not eligible");
        }
    }
}