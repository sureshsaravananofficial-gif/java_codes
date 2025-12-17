import java.util.Scanner;

public class string_palindrome {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        String s= sc.nextLine();
        StringBuilder st = new StringBuilder(s);

        System.out.println(st.reverse());


        String str = st.toString();

        if(s.equals(str)){
            System.out.println("is  palindrome");
        }
        else {
            System.out.println("is not palindrome");
        }
    }
}
