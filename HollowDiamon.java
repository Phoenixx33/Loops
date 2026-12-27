public class HollowDiamon {
    public static void main(String[] args) {
        int num=6;
        holloDiamond(num);
    }
    static void holloDiamond(int num){
        int i,j;
        for(i=1; i<=num; i++){
            for(j=num-1; j>=i; j--){
                System.out.print(" ");
            }
            for(j=1; j<=2*i-1; j++){
                //System.out.print("*");
                if(j==1||j==2*i-1){
                    System.out.print("*");
                }
                else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
        for(i=1; i<=num-1; i++){
            for(j=1; j<=i; j++ ){
                System.out.print(" ");
            }
            for(j=2*num-3; j>=2*i-1; j-- ) {
                //System.out.print("*");
                if(j==2*num-3||j==2*i-1){
                    System.out.print("*");
                }else {
                    System.out.print(" ");
                }

            }
            System.out.println();
        }
    }
}
