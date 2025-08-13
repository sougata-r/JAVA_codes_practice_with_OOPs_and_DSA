class cal {
    int le;
    int br;
    int he;

    int vol() {
        return le * br * he;
    }

    //    void set(int l,int b,int h){
//        le=l;
//        br=b;
//        he=h;
//    }
    cal(int l, int b, int h) {
        le = l;
        br = b;
        he = h;
    }
}
    class p8 {
        public static void main(String[] args) {
            cal obj1 = new cal(5, 1, 3);
//        obj1.set(2,4,8);
//        obj1.set(1,4,2);
            System.out.println(obj1.vol());
        }
    }

