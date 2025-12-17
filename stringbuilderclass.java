public class stringbuilderclass {
    public static void main(String[] args){
        StringBuilder sb = new StringBuilder("i love programming");

        System.out.println(sb.length());

        sb.append(" gaming");
        System.out.println(sb);

        sb.insert(18 , " and");
        System.out.println(sb);

        sb.replace(2, 6, "like");
        sb.replace(2,3, "L");
        System.out.println(sb);

        sb.delete(19, 23);
        System.out.println(sb);

    }
}

