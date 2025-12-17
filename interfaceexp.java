public class interfaceexp {

    interface a {
        void sound();

        interface b {
            void sound();
        }

        interface d {
            void sound();
        }

        static class c implements a, b {
            public void sound() {
                System.out.println("meow");
            }
        }

        static class e implements b,d{
            public void sound(){
                System.out.println("barks");
            }
        }


        public static void main(String[] args) {
            c c1 = new c();
            c1.sound();


            e e1 = new e();
            e1.sound();
        }

    }

}