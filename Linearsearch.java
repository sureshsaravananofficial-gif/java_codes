import java.util.Scanner;

public class Linearsearch {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        System.out.println("size of array is" + " " + n);
        int [] arr = new int[n];
        int i;
        int k;
        String ans = "value is not matched";

        for(i=0; i<n; i++){         //input
             arr[i] = sc.nextInt();
        }

        System.out.println("enter key value");    // key value
        k = sc.nextInt();

        for(i=0; i<n; i++){       //output
            if (arr[i] == k) {
                ans = "the value is matched";
                break;
            }
        }

        System.out.println(ans);

    }
}
