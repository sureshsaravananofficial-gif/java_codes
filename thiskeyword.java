public class thiskeyword {

    static class teacher{
        String myname;

        void setMyname(String myname){
            this.myname = myname;
        }

    }


    public static void main(String[] args) {
        teacher t1 = new teacher();
        t1.setMyname("mark");

        System.out.println(t1.myname);
    }

}
