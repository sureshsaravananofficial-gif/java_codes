import java.util.Scanner;

public class custom_exception {

    static class NotValidException extends Exception{

        public NotValidException(String s){
            super(s);
        }

    }


    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try{
            int age = sc.nextInt();
            if(age < 18){
                throw new NotValidException("you are not eligible");
            }
        } catch (NotValidException e) {
            System.out.println(e);
        }
    }

}
