import java.util.*;
class array {
    static void printarr(int[] a,int i){
        if(i==a.length)
            return;
        System.out.println(a[i]);
        printarr(a,i+1);
    }
    static int max(int[] a,int i){
        if(i==a.length-1)
            return a[i];
        int s=max(a,i+1);
        //Math.max(a[i],s);
        return Math.max(a[i],s);
    }
    static int sum(int[] a,int i){
        if(i == a.length) return 0;

        int s=sum(a,i+1);
        return s+a[i];
    }
    static int mul(int[] a,int i) {
        if (i == a.length) return 1;

        int s = mul(a, i + 1);
        return s * a[i];
    }
    static int linearsearch(int[] a, int key,int i){
        if(a[i]==key)
            return i;
        return linearsearch(a,key,i+1);

    }
    static ArrayList<Integer>all(int[] a,int n,int key,int i){
        ArrayList<Integer> ans=new ArrayList<>();
        if(a[i]==key)
            ans.add(i);
        ArrayList<Integer> sans=all(a,n,key,i);
        ans.addAll(sans);
        return ans;
    }

    public static void main(String[] args) {
        int[] a={1,2,3,4,5};
        printarr(a,0);
        System.out.println(max(a,0));
        System.out.println(sum(a,0));
        System.out.println(mul(a,0));
        System.out.println(linearsearch(a,5,0));
    }
}
