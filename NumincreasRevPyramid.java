public class NumincreasRevPyramid {
    public static void main(String[] args) {
        int num = 7;
        reversePyramid(num);
    }

    static void reversePyramid(int num) {
        int i, j;
//        case-1:
//        int res=1;
//        for(i=1; i<=num; i++){
//            for(j=num; j>=i; j--){
//                System.out.print(res);
//                res=res+1;
//            }
//            System.out.println();
//            res=1;
//        }
//
//        case-2:
//         for(i=1; i<=num; i++){
//             for(j=num; j>=i; j--){
//                 System.out.print(j);
//             }
//             System.out.println();
//         }
//        case-3:
        for (i = num; i >= 1; i--) {
            for (j = 1; j <= i; j++) {
                System.out.print(j);
            }
            System.out.println();
        }

    }
}
//same code different usages