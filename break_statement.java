public class break_statement {
    public static void main(String[] args){
        int i = 1;

        for (i=1; i<=10; i++){
            if(i == 8)
                continue;
            System.out.println(i);
        }
    }
}
