import java.io.BufferedWriter;
import java.io.FileWriter;

public class file_handling_bufferwriter {

//faster than file writer
    public static void main(String[] args) {
        try{
            FileWriter fw = new FileWriter("buffer.txt",true);
            BufferedWriter bw = new BufferedWriter(fw);
            bw.write("hey man");
            bw.newLine();
            bw.write("are you okay");
            bw.append("what happen");
            bw.close();
            System.out.println("write successful");
        } catch (Exception e) {
            System.out.println("something happen");
        }
    }

}
