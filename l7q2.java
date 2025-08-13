//Write a java program which will accept students details like Student
//RollNo, Name, Subject, Marks from the keyboard using scanner class, stored the same in
//a file. Again open the file, read the content and display all.

import java.io.*;
import java.util.Scanner;

public class l7q2 {
    public static void main(String[] args) throws IOException {
        Scanner sc=new Scanner(System.in);

        try {
            FileOutputStream fout=new FileOutputStream("l7q2.txt");
            FileWriter fw=new FileWriter("l7q2.txt");
            int roll= sc.nextInt();
            String name=sc.next();
            String sub= sc.next();
            int marks=sc.nextInt();
            fw.write(roll+" "+name+" "+sub+" "+marks);
            System.out.println("data saved");
            FileInputStream fin=new FileInputStream("l7q2.txt");
            int data;
            while ((data= fin.read())!=-1)
                System.out.println(data);
        }
        catch (FileNotFoundException e){
            System.out.println("File not found");

        }
        catch (IOException i)
        {
            System.out.println(i.getMessage());
        }
        //fin.close();

    }
}
