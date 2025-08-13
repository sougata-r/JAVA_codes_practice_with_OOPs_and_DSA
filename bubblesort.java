class bubblesort1 {


    static void bsort(int a[]) {
        int n = a.length;
        int flag;
        for (int i = 0; i < n - 1; i++) {
            flag=0;
            for (int j = 0; j < n - i - 1; j++) {
                if (a[j] > a[j+1]) {
                    int temp = a[j];
                    a[j] = a[j+1];
                    a[j+1] = temp;
                }
                flag=1;
            }
        }
    }


    public static void main(String[] args) {
        int[] a = {5, 1, 7, 2, 9};
        bsort(a);
        for(int i=0;i<a.length;i++)
            System.out.print(a[i]);
    }
}