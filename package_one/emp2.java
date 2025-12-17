package package_one;


public class emp2 {

    static class employee2 extends emp1.employee1 {
        String name = "praveen";
    }

    public static void main(String[] args) {
        employee2 e2 = new employee2();
        System.out.println(e2.name);

        System.out.println(e2.salary);

    }
}
