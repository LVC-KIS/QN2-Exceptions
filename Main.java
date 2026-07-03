import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Main {
    public static void main(String[] arg){
        try(BufferedReader br = new BufferedReader(new FileReader("ElvisCsv.csv"))){
            String line = br.readLine();
            System.out.println(line);
        }catch(IOException e){
            System.out.println("Error reading file " + e.getMessage());
        }
    }
}
