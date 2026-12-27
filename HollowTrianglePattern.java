public class HollowTrianglePattern {
    public static void main(String[] args) {
        int n=6;
        hollowTriangle(n);
    }
    static void hollowTriangle(int n){
        int i,j;

        for(i=1; i<=n; i++){
            for(j=n-1; j>=i; j--){
                System.out.print(" ");
            }
            for(j=1; j<=2*i-1; j++ ){
                //System.out.print("*");
                if(i==1||j==1||i==n||j==2*i-1){
                    System.out.print("*");
                }
                else{
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
        for(i=1; i<=n; i++){
            for(j=2; j<=i; j++){
                System.out.print(" ");
            }
            for(j=2*n-1; j>=2*i-1; j--){
//                System.out.print("*");
                if(i==1||j==2*n-1||j==2*i-1){
                    System.out.print("*");
                }
                else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }



    }
}
