import java.util.Scanner;


public class endsem3 {
    int r;String name;double cgpa;
    void input() {
        Scanner sc = new Scanner(System.in);

        this.r = sc.nextInt();
        this.name = sc.next();
        this.cgpa = sc.nextDouble();
    }
    void display(){
        input();
           System.out.println("Stu" + r + name + cgpa);
          }

    public static void main(String[] args) {
        endsem3 o1=new endsem3();
        endsem3 o2=new endsem3();
        o1.input();
        o2.input();
        o1.display();
        o2.display();
    }


}
