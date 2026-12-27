public class RevNumTriangle {
    public static void main(String[] args) {
        int n = 6;
        revNum(n);
    }

    static void revNum(int n) {
        int i, j;
        int res=1;
        for (i = 1; i <= n; i++) {
            for (j = 1; j <= i; j++) {
                System.out.print("-");
            }
            for(j=i; j<=n; j++){
                System.out.print(j+" ");

            }
            System.out.println();
        }

        for (i = 1; i <= n-1; i++) {
            for (j = n-1; j >= i; j--) {
                System.out.print("-");
            }
            for(j=n-i; j<=n; j++){
                System.out.print(j+" ");

            }
            System.out.println();
        }
    }
}

