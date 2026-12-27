public class ZeroOneTriangle {
    public static void main(String[] args){
        int num= 7;
        zeroOne(num);
    }
    static void zeroOne(int num){
        int i, j;
        for(i=1; i<=num; i++){
            for(j=1; j<=i; j++){
                if((i+j)%2==0){
                    System.out.print(1+" ");
                }
                else {
                    System.out.print(0+" ");
                }
            }
            System.out.println();
        }
    }

}
