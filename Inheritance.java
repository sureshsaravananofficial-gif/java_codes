public class Inheritance {

    public static void eat() {
        System.out.println("eating");
    }

    public void walk() {
        System.out.println("walking");
    }

    static public class dog extends Inheritance {


        public void run(){
            System.out.println("running");
        }

    }
    public static void main(String[] args){
        dog a = new dog();
        a.eat();
        a.walk();
        a.run();


    }
}

