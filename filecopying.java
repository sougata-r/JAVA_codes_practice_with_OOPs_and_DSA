import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

public class filecopying {
    public static void main(String[] args) {
        try {

            FileInputStream fin=new FileInputStream("jui.txt");
            FileOutputStream fout=new FileOutputStream("copy.txt");

            int data;
            while ((data=fin.read())!=-1)
                fout.write(data);
                System.out.println("data copied");
        }
        catch (FileNotFoundException e) {
            System.out.println(e.getMessage());
        }
        catch (IOException i){
            System.out.println(i.getMessage());
        }
    }
}
