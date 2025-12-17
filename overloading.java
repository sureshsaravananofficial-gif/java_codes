// Function Overloading
// Allows multiple functions with the same name, differing in parameter type or count.


public class overloading {
    public static void display(int num1, int num2) {
        System.out.println("Integer: " + (num1 + num2));
    }

    public static void display(String s) {

        System.out.println("String: " + s);
    }

    public static void main(String[] args) {
        display(5,6);         // Calls the first function
        display("hello");   // Calls the second function
    }

}
