class p3 {
    public static void main(String[] args) {
        int i=0,j=0,k=0;
        int[][] a=new int[4][4];
        for( i=0;i<4;i++){
            for ( j=0;j<i;j++) {
                a[i][j]=k;
                k++;
            }
            }
        for( i=0;i<4;i++){
            for ( j=0;j<i;j++) {
                System.out.print(a[i][j] + " ");
            }
                System.out.println();

        }
    }
}
