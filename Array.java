// add a mark of students in an array

import java.util.jar.JarOutputStream;

public class Array {
    public static void main(String[] args){
        int marks1 = 23;                     // its take a large amount of storage
        int marks2 = 45;
        int marks3 = 45;
        int marks4 = 67;
        int marks5 = 56;
        int marks6 = 65;

        System.out.println(marks5);

        int [] marks = new int[5];    // initialize a size of array and store the values
        marks[0] = 23;
        marks[1] = 45;
        marks[2] = 34;
        marks[3] = 43;
        marks[4] = 90;
    System.out.println(marks[3]);


       int [] mark = {23,45,65,67,45,32,12,34};  // using when the values are known
        System.out.println(mark[1]);

        System.out.println(mark.length);  // find the length of the array

        Float [] num = new Float[3];  // array in float
        num[0] = 0.0F;
        num[1] = 0.5F;
        System.out.println(num[1]);



        String [] s = new String[5]; // array in string
        s[0] = "ram";
        s[1] = "sai";
        s[2] = "ryan";

        System.out.println(s[2]);

        System.out.println(mark); // memory address

    }
}
