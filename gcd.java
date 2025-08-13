class gcd {
    static int gcd1(int x,int y) {
        while (x % y != 0) {
            int r = x % y;
            x = y;
            y = r;

        }
        return y;
    }
    static int gcd2(int x,int y) {
        if (y==0) return x;
        return gcd2(y,x%y);
    }
    static int lcm(int x,int y) {
        if (y==0) return x;
        return ((x*y)/gcd2(x,y));
    }

    public static void main(String[] args) {
        System.out.println(gcd1(160,20));
        System.out.println(gcd2(160,20));
        System.out.println(lcm(160,20));
    }
}
