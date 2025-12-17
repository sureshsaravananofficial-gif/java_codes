import java.util.Scanner;

public class throw_keyword {


    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try{
            int a = 10;
            System.out.println(a);
            throw new Exception("error made by me");
        } catch (Exception e) {
            System.out.println(e);
        }

        try{
            int age = sc.nextInt();
            if(age < 1){
                throw new Exception("enter your age correctly");
            }
            System.out.println(age);
        } catch (Exception e) {
            System.out.println(e);
        }

    }
}
