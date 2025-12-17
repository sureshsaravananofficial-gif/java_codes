import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;

public class file_handling_filereader {


    public static void main(String[] args) {

        try {
            FileReader fr = new FileReader("output.txt");
            int c = fr.read();
            System.out.println((char)c);
            c = fr.read();
            System.out.println((char)c);
            c = fr.read();
            System.out.println((char)c);
            c = fr.read();
            System.out.println((char)c);
            c = fr.read();
            System.out.println((char)c);
            System.out.println("read successful");
            fr.close();
        } catch (Exception e) {
            System.out.println("something happen");
        }

        try {
            FileReader fr = new FileReader("test.txt");
            int c = fr.read();
            System.out.println((char)c);
            while (c != -1){
                c = fr.read();
                System.out.println((char)c);
            }
            System.out.println("read successful");
            fr.close();
        } catch (Exception e) {
            System.out.println("something happen");
        }

        try{
            FileReader fr = new FileReader("test.txt");
            BufferedReader br = new BufferedReader(fr);

            String line = br.readLine();
            System.out.println(line);
            br.close();

        } catch (Exception e) {
            System.out.println("something happen");
        }

    }
}
