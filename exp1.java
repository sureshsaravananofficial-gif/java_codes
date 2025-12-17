import java.util.Scanner;

public class exp1 {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            System.out.print("Enter value of n: ");
            int n = sc.nextInt();

            int[] squares = new int[n];
            for (int i = 0; i < n; i++) {
                squares[i] = sc.nextInt();
            }

            System.out.println("Squares from 1 to " + n + ":");
            for (int sq : squares) {
                int squ = sq * sq;
                System.out.print(squ + " ");
            }
        }
    }

