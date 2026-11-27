import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class Filewriter {
    static void main(String[] args) {

        String Filename = "java-class.txt";
        try {
            FileWriter writer = new FileWriter(Filename);
            writer.write("i am a Student");
            writer.flush();



        } catch (IOException e) {
            System.out.println("Exception occur" + e.getMessage());
        }


    }
}
