public class object {
    static class vivo{
        int price = 12000;
        int ram = 12;
        int storage = 128;
        String color = "black";
    }
    static class oppo{
        int price = 13000;
        int ram = 10;
        int storage = 156;
        String color = "white";
    }
    static class samsung{
        int price = 17000;
        int ram = 16;
        int storage = 256;
        String color = "sliver";
    }

    public static void main(String[] args) {
        vivo v1 = new vivo();
        oppo o1 = new oppo();
        samsung s1 = new samsung();


        System.out.println(v1.ram);
        System.out.println(o1.color);
        System.out.println(s1.price);
    }
}
