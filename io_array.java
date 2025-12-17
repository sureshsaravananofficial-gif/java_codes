import java.util.Scanner;

public class io_array {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
       /* int [] marks = new int[5];              // for limited values exp only 5 students marks

        marks[0] = sc.nextInt();
        marks[1] = sc.nextInt();
        marks[2] = sc.nextInt();
        marks[3] = sc.nextInt();
        marks[4] = sc.nextInt();

        System.out.println(marks[3]); */


        int n =sc.nextInt();
        System.out.println("size of array is" + " " + n);
       int [] arr = new int[n];                // using for loop for large set of values exp n students marks
       int i;


       for(i = 0; i<n; i++){  // output
           arr[i] = sc.nextInt();
       }
        System.out.println("value of index 2" + " " +arr[0]);
        System.out.println("value of index 1" + " " +arr[1]);
        System.out.println("input list");

        for(i = 0; i<arr.length; i++){     // input
            System.out.println(arr[i]);
        }
    }
}
