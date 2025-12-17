public class Typecasting {
    public static void main(String[] args){// widening type conversion
        int x = 2000;
        System.out.println(x);

        long l = x;   // change a datatype using type conversion (widening type conversion)
        System.out.println(l);

       // explicit type conversion (user define)
      long num = 400000L;
      System.out.println(num);

      // int d = num;
     // System.out.println(d);

        short d = (short)num;    // error because long is higher than integer so could not convert it is a lossy conversion
        System.out.println(d);

        // int d = (int)num;
        // System.out.println(d);

        // lossy conversion

        int u = 140;
        byte b = (byte)u;
        System.out.println(b);

//        byte r = u;*/

    }
}
