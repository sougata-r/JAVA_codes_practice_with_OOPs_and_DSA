//Write a program in Java to copy the content of a given file to another
//user entered file using character stream (using File Reader and FileWriter Classes) and
//byte Stream (using FileInputStream and FileOutputStream Class).

import java.io.*;
public class d8 {
    public static void main(String[] args) {
        try {
            FileInputStream fin=new FileInputStream(args[0]);
            FileOutputStream fout=new FileOutputStream(args[1]);
            int data;
            while ((data= fin.read())!=-1){
                fout.write(data);
//                System.out.println("file copied");
            }
            System.out.println("file copied");
            fin.close();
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

// runtime java filename sourcefile destination file