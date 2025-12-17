public class abstarct_exp {
   abstract static class punch {
       abstract public void ac_control();
       abstract public void gear_system();
   }
   static class base_model extends punch{
       public void ac_control(){
           System.out.println("ac on/off manual");
       }
       public void gear_system(){
           System.out.println("manual");
       }
   }
   static class top_model extends punch{
       public void ac_control(){
           System.out.println("ac on/off automatic");
       }

       @Override
       public void gear_system() {
           System.out.println("automatic");
       }
   }
   public static void main(String[] args){
       base_model a = new base_model();
       a.gear_system();


       top_model b = new top_model();
       b.gear_system();
   }
}


