class cons{
    int l;
    int b;
    cons(){
        System.out.println("hello");
    }
    cons(int a,int b){
        l=a;
        this.b=b;
        System.out.println(a*b);
    }
    cons(float a){
        System.out.println(a);
    }
    double cons(double x,double y){

        return x+y;
    }
}

class p9 {
    public static void main(String[] args) {
        cons obj=new cons(5,3);
        cons obj1=new cons(6.5f);
        double a=8.9;
        double b=9.1;
        //cons obj2=new cons();
        System.out.println(obj.cons(4.5,7.1));
    }
}
