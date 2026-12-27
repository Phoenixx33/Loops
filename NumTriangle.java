public class NumTriangle {
    public static void main(String[] args) {
        int n;
        n = 5;
        triangle(n);
    }

    public static void triangle(int n) {
        int i, j;


        for (i = 1; i <= n; i++) {

            for (j = n - 1; j >= i; j--) {
                System.out.print("-");
            }

            for (j = 1; j <= i; j++) {
                System.out.print(i+""+j+" ");
            }
            System.out.println();


        }

    }
}
