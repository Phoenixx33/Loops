public class SierpinskiTriangle {
    public static void main(String[] args) {
        int num=8;
        sierpiniski(num);
//        pattern();
    }
    static void sierpiniski(int num){
        int i,j;
        for(i=0; i<num; i++){
            for(j=0; j<num-i; j++){
                System.out.print(" ");
            }
            for(j=0; j<=i; j++){

                if((j & (i-j))==0){
                    System.out.print("* ");
                }
                else {
                    System.out.print("  ");
                }
            }
            System.out.println();
        }
    }



}
