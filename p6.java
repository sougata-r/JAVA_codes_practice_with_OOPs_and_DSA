class overloading{
    void x(){
        System.out.println("hello");
    }
    void x(int a){
        System.out.println(a%2);
    }
    void x(int a,int b){
        System.out.println(a*b);
    }
    void x(float a){
        System.out.println(a/2);
    }
}


class p6 {
    public static void main(String[] args) {
        overloading obj=new overloading();
        obj.x();
        obj.x(234);
        obj.x(2.4f);
        obj.x(8,4);
    }
}
