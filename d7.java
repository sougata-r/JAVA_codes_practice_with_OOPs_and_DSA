import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

public class d7 {
    public static void main(String[] args) {
        try {
            FileOutputStream fout=new FileOutputStream("abc.txt");
            fout.write(6);
            System.out.println("data saved");
        } catch (FileNotFoundException e) {
            System.out.println(e.getMessage());
        }
        catch(IOException i){
            System.out.println(i.getMessage());
        }
    }
}
