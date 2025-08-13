class insertionsort {
    static void Isort(int[] a,int n){
        n=a.length;

        for (int i=1;i<n;i++){
            int j=i-1;

            while(j>0 && a[j]<a[j-1]){
                int temp=a[j];
                a[j]=a[j-1];
                a[j-1]=temp;
                j--;

            }
        }
    }




    public static void main(String[] args) {
        int[] a = {5, 1, 7, 2, 9};
        Isort(a,5);
        for (int i=0;i<a.length;i++)
            System.out.print(a[i]+" ");
    }
}
