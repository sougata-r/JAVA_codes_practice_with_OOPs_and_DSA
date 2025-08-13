import java.util.Scanner;

class account{
    int acc_no;
    double balance;
    void input(int a,double b ){
        acc_no=a;
        balance=b;

    }
}
class person extends account{
    String name;
    int aadhar_no;
    void input(int acc_no, double balance, int a,String b ){
        input(acc_no, balance);
        aadhar_no=a;
        name=b;

    }
    void display(){
        System.out.println("name: "+name+" aadhar number:"+aadhar_no+" account number:"+acc_no+" balance:"+balance);
    }
}


class p7 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter no of persons:");
        int m=sc.nextInt();
        sc.nextLine();
        person[] persons=new person[m];

        for (int i=0;i<m;i++){
            System.out.println("enter the details of person:"+(i+1)+":");

            System.out.println("enter acc no:");
            int a=sc.nextInt();
            System.out.println("enter balance:");
            double b=sc.nextDouble();
            sc.nextLine();
            System.out.println("enter name:");
            String n=sc.next();
            System.out.println("enter aadhar num:");
            int d=sc.nextInt();
            persons[i]=new person();
            persons[i].input(a,b,d,n);
        }

        for (int i=0;i<m;i++){
            persons[i].display();
        }

    }
}
