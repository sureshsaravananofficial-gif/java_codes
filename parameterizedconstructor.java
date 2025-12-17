public class parameterizedconstructor {

    static class employee{
        int salary;
        String department;

        employee(){
            salary = 2000;
            department = "electrical";

        }

        employee(int a){
            System.out.println("employee_id" +a);
            salary = 3000;
            department = "computer";
        }

    }

    public static void main(String[] args) {
        employee e1 = new employee();
        System.out.println(e1.salary);
        System.out.println(e1.department);


        employee e2 = new employee(5);
        System.out.println(e2.salary);
        System.out.println(e2.department);
    }


}
