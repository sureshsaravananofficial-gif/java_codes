public class constructorsexp {

    static class student{
        int marks;
        String name;

        student(){
            marks = 34;
            name = "jhon";
            System.out.println("hello");
        }
    }

    public static void main(String[] args) {
        int a;
        a=10;
        System.out.println(a);

        student s1 = new student();
        student s2 = new student();
        System.out.println(s1.name);
        System.out.println(s1.marks);
    }

}
