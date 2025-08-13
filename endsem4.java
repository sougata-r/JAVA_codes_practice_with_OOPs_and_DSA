class area{
    area(int l,int b){
        System.out.println(l*b);
    }
    area(int l,int b,int h){
        System.out.println(l*b*h);
    }
}
public class endsem4 {
    public static void main(String[] args) {
        area o1=new area(3,4,5);
        area o2=new area(1,2);
    }

}
