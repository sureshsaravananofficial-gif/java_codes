//read a positive number and sum of it until read a negative number then stop execute


import java.util.Scanner;

public class sum_positive_number {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int num;
        int sum = 0;

        do {
            num = sc.nextInt();
            sum = sum + num;
        }while(num > 0);
        System.out.println("sum" + sum);
    }
}
