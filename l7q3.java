//Write a program in Java to copy the content of a given file to another
//user entered file using character stream (using File Reader and FileWriter Classes) and
//byte Stream (using FileInputStream and FileOutputStream Class).

import java.io.*;
public class l7q3 {
    public static void main(String[] args) {
        try {
            FileInputStream fin=new FileInputStream("abc.txt");
            FileOutputStream fout=new FileOutputStream("xyz.txt");
            int data;
            while ((data= fin.read())!=-1){
                fout.write(data);
//                System.out.println("file copied");
            }
            System.out.println("file copied");
            fin.close();
            fout.close();

            //character stream
            FileReader fr=new FileReader("jui.txt");
            FileWriter fw=new FileWriter("abc.txt");
            int data2;
            while ((data2=fr.read())!=-1)
                fw.write(data2);
            System.out.println("file copied");
        }
        catch(FileNotFoundException e){
            System.out.println(e.getMessage());
        }
        catch (IOException i){
            System.out.println(i.getMessage());
        }

    }
}
