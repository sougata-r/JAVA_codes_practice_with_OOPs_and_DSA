
import java.io.*;
public class d9 {
    public static void main(String[] args) {
        try {
            FileInputStream fin=new FileInputStream("abc.txt");

            int data;
            while ((data= fin.read())!=-1){
                System.out.print((char) data);
            }

            fin.close();
            FileOutputStream fout=new FileOutputStream("abc.txt");
            String ndata="hii i am cpoying";
            fout.write(ndata.getBytes());
            System.out.println("file copied");
            fout.close();
        }
        catch(FileNotFoundException e){
            System.out.println(e.getMessage());
        }
        catch (IOException i){
            System.out.println(i.getMessage());
        }

    }
}
