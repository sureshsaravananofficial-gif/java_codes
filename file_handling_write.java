import java.io.FileWriter;

public class file_handling_write {

    public static void main(String[] args) {

        try {
            FileWriter fw = new FileWriter("output.txt");
            fw.write("hello world");
            fw.close();
            System.out.println("write successful");
        } catch (Exception e) {
            System.out.println("something has happen");
        }

        try {
            FileWriter fw = new FileWriter("test.txt");
            fw.write("hey");
            fw.close();
            System.out.println("write successful");
        } catch (Exception e) {
            System.out.println("something has happen");
        }

        try {
            FileWriter fw = new FileWriter("test.txt",true);
            fw.append("budddy");
            fw.close();
            System.out.println("update successful");
        } catch (Exception e) {
            System.out.println("something has happen");
        }


    }


}
