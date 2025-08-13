import java.util.*;
class areacal{

    static double area(double rad){
        return 3.14*rad*rad;
    }
    static double area(int b,int h){
        return 0.5*b*h;
    }
    static double area(int s){
        return s*s;
    }
    public static void main(String[] args){

        Scanner sc=new Scanner(System.in);
        System.out.println("Enter choice:");
        System.out.println("1.Circle" +"2.Triangle"+"3.Square");
        //System.out.println("2.Triangle");
       // System.out.println("3.Square");
        int ch=sc.nextInt();
        switch(ch){
            case 1:
                System.out.println("Enter radius:");
                double r=sc.nextDouble();
                System.out.println("circle:"+ area(r));
                break;
            case 2:
                System.out.println("Enter b and h:");
                int b=sc.nextInt();
                int h=sc.nextInt();

                System.out.println("Triangle:"+areacal.area(b,h));
                break;
            case 3:
                System.out.println("Enter side:");
                int s=sc.nextInt();
                System.out.println("Square:"+areacal.area(s));
                break;

            default:
                System.out.println("Invalid choice");
        }
    }
}