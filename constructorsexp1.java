public class constructorsexp1 {

    static class a{
        int salary ;
        String name;

        a(){
            salary = 2000;
            name = "jhon";
        }

        a(int a){
            salary = 3000;
            name = "praveen";

        }

        a(int a, int b){
            salary = 4000;
            name = "naveen";
        }



    }


    public static void main(String[] args) {
        a abj1 = new a();
        System.out.println(abj1.salary);
        System.out.println(abj1.name);


        a abj2 = new a(1);
        System.out.println(abj2.salary);
        System.out.println(abj2.name);

        a abj3 = new a(2, 3);
        System.out.println(abj3.salary);
        System.out.println(abj3.name);



    }

}
