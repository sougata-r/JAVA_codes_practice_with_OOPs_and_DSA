import java.util.ArrayList;

class a1 {
    public static void main(String[] args) {
       Integer i=Integer.valueOf(5);
        System.out.println(i);
        ArrayList<Integer> l1=new ArrayList<>();
        l1.add(5);
        l1.add(6);
        l1.add(7);
        l1.add(8);
        System.out.println(l1);
        for(i=0;i<l1.size();i++)
            System.out.println(l1.get(i));
        l1.get(2);
        l1.add(2,100);
        System.out.println((l1));
        l1.set(4,200);
        System.out.println(l1);
//        l1.remove(3);
//        System.out.println(l1);
        l1.remove(Integer.valueOf(100));
        System.out.println(l1);

        boolean ans=l1.contains(Integer.valueOf(100));
        System.out.println(ans);

        boolean ans1=l1.contains(Integer.valueOf(200));
        System.out.println(ans1);

    }
}
