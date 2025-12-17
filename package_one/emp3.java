package package_one;

import package_two.emp4;

public class emp3 {

    public static class employee3 extends emp4.employee4 {
        String name = "naveen";
    }

    public static void main(String[] args) {
        employee3 e3 = new employee3();
        System.out.println(e3.name);
    }

}
