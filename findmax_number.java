import java.util.Scanner;

public class findmax_number {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int max_value = Integer.MIN_VALUE;

        for(int i=1; i<=n; i++){
            int current = sc.nextInt();
            max_value = Math.max(max_value, current);
            System.out.println("the maximum value is " + max_value);
        }
    }
}
