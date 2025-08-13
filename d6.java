import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

public class d6 {
    public static void main(String[] args) {
       try {
           FileInputStream obj = new FileInputStream("jui.txt");
           int data;
           while((data=obj.read())!=-1)
               System.out.print((char) data);
       }
       catch (FileNotFoundException e) {
           System.out.println(e.getMessage());
       }
       catch (IOException i){
           System.out.println(i.getMessage());
       }

    }
}
