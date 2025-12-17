import java.util.Scanner;
public class Reading_statement {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println();
      int x = sc.nextInt();
        System.out.println(x);

        int y = sc.nextInt();
        System.out.println(y * y);

        // syntax
        float f = sc.nextFloat();
        System.out.println(f);

        byte b = sc.nextByte();
        System.out.println(b);

        long l = sc.nextLong();
        System.out.println(l);

        short s = sc.nextShort();
        System.out.println(s);

        String t = sc.next();
        System.out.println(t);

       float r = sc.nextFloat();
        System.out.println(r);

        String str = sc.next();
       System.out.println(str);

       String str1 = sc.nextLine();
      System.out.println(str1);

        boolean u = sc.nextBoolean();
       System.out.println(u);

        char c = sc.next().charAt(0); // scanner not read a single character so we use string and then read a character
       System.out.println(c);

    }
}

