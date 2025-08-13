import java.util.Scanner;
class count1{
    int[] a={5,5,3,4,5,2,4};

    void count2(){
        Scanner sc=new Scanner(System.in);
        //System.out.println("enter number:");
        int x=sc.nextInt();
        int c=0;
        for(int i=0;i<a.length;i++){
            if(a[i]==x){
                c++;
            }

        }
        for (int i=0;i<a.length;i++)
            System.out.println("occurance of: "+ a[i]+ "is:"+c);


    }


}


class q5 {
    public static void main(String[] args) {
        count1 obj=new count1();
        obj.count2();

    }
}