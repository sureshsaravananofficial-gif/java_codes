package package_one;

public class emp1 {

    static class employee1{
        String name = "mark";
        protected int salary = 2000;
    }

    public static void main(String[] args) {
        employee1 e1 = new employee1();
        System.out.println(e1.salary);
        System.out.println(e1.name);
    }

}
