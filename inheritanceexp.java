public class inheritanceexp {

    static class animal{
        void eat(){
            System.out.println("eating");
        }
    }

    static class horse extends animal{
        void run(){
            System.out.println("running");
        }
    }

    static class dog extends animal{
        void bark(){
            System.out.println("barks");
        }
    }

    static class cat extends dog{
        void meow(){
            System.out.println("meow");
        }
    }

    public static void main(String[] args) {
        animal a1 = new animal();
        dog d1 = new dog();
        cat c1 = new cat();
        horse h1 = new horse();

        a1.eat();
        d1.bark();
        c1.meow();

        d1.eat();

        c1.bark();

        c1.eat();

        h1.run();
        h1.eat();



    }


}
