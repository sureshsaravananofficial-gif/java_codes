public class this_keyword {
    static class car{
        int model_year;
        String model_name ;
        int mileage;


        car(int model_year, String model_name, int mileage){
           this.model_year = model_year;
           this. mileage = mileage;
           this.model_name = model_name;

        }
    }


    public static void main(String[] args){

        car c1 = new car(2007, "tata", 23);
        
        System.out.println(c1.model_year);
        System.out.println(c1.mileage);
        System.out.println(c1.model_name);

    }
}
