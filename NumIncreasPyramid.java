public class NumIncreasPyramid {
    public static void main(String[] args){
        int n= 5;
        increasPiramid(n);
    }
    public static void  increasPiramid(int n){
        int i, j;
        for(i=1; i<=n; i++){
            for(j=1; j<=i; j++){
                System.out.print(j);
            }
            System.out.println();
        }
    }


}
