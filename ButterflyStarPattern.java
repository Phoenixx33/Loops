public class ButterflyStarPattern {
    public static void main(String[] args){
        int num=6;
        butterfly(num);
    }
    static void butterfly(int num){
        int i, j;
//        for(i=1; i<=num; i++){
//            for(j=1; j<=2*num; j++){
//                //System.out.print("*");
//                if (j > i && j <= 2 * num - i) {
//                    System.out.print(" ");
//                }else {
//                    System.out.print("*");
//                }
//            }
//            System.out.println();
//
        for(i=num; i>=1; i--){
            for(j=1; j<=2*num; j++){
                //System.out.print("*");
                if (j > i && j <= 2 * num - i) {
                    System.out.print(" ");
                }else {
                    System.out.print("*");
                }
            }
            System.out.println();
        }
    }
}
