public class PalindromePattern {
    public static void main(String[] args) {
        int num = 6;
        palindrome(num);
    }

    static void palindrome(int num) {
        int i, j;

        for (i = 1; i <= num; i++) {

            for (j = 1; j <= 2 * (num - i); j++) {
                System.out.print("-");
            }

                for (j = i; j >= 1; j--) {
                    System.out.print(j + " ");
                }
                for (j = 2; j <= i; j++) {
                    System.out.print(j + " ");
                }


            System.out.println();

        }
    }
}
