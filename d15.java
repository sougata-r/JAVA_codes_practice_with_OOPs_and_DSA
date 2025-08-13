import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileReader;

public class d15 {
    public static void main(String[] args) {
        try{
        FileInputStream fin=new FileInputStream("xyz.txt");
        BufferedReader br=new BufferedReader(new FileReader("xyz.txt"));
        int c=0,w=0,l=0;
        String lin;
        while ((lin=br.readLine())!=null) {
            l++;
            c+=lin.length();
            String[] wo=lin.trim().split("\\s");
            w+=wo.length;

        }
            System.out.println(c+" "+l+" "+w);
        }
        catch (FileNotFoundException e) {
            System.out.println(e);

        }
        catch (Exception e){
            System.out.println(e);
        }

    }
}
