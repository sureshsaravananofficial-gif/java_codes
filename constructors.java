public class constructors {
   static class house {                    // class
       int bhk;
       String site_name;
       int estimate;
       String color;

       house() {
           bhk = 2;
           site_name = "ck_Construction";
           estimate = 2000000;
           color = "orangeRed";

       }
       house(int a){
           System.out.println(a);
       }
   }

       static class home{
          int bhk;
          String site_name;
          String color;


          home() {
              bhk = 3;
              site_name = "sk_Construction";
              color = "blueBerry";
           }

       }
    static class house1{
        int bhk;
        String Construction_name;
        String color;

        house1(){
            bhk = 4;
            Construction_name = "pk_constructions";
            color = "bluegreen";
        }
    }



    public static void main(String[] args){
       house1 d = new house1();
       house d1 = new house(5);
        System.out.println(d.color);



    }



}
