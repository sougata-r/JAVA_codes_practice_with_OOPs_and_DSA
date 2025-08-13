//class parent{
//    static void display(){
//        System.out.println("a");
//    }
//}
//class child extends parent{
//    static void display(){
//        System.out.println("b");
//    }
//}
//
//public class endsem15 {
//    public static void main(String[] args) {
//        parent o1=new parent();
//        o1.display();
//    }
//}
class endsem15 {
    public static void main(String[] args) {

        String s1 = "pqr";
        String s2 = new String("pqR" );
        System.out.println(s1.compareTo(s2));
        System.out.println(s1==s2);
    }
}
