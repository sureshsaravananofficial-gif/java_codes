import java.util.Scanner;

public class finally_keyword {


    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int err =0;
        try{
            int a = sc.nextInt();
            err = 0;
        }catch (Exception e){
            System.out.println(e);
            err = 1;
        }
        finally{
            if(err == 1){
                System.out.println("error found");
            }else{
                System.out.println("not error found");
            }
        }

    }

}
