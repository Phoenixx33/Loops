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

    static void pattern(){
        int i, j;
        for(i=1; i<=5; i++ ){
            for(j=1; j<=5; j++){
                if(i>=j){
                    System.out.print("*");
                }
                if(j>=i) {
                    System.out.print("*");
                }else {
                    System.out.print(" ");
                }
                if(j>=5+1-i) {
                    System.out.print("*");
                }else {
                    System.out.print(" ");
                }
                if(i+j==7){
                    System.out.print("7");
                }
                else {
                    System.out.print(" ");
                }



            }
            System.out.println();
        }

    }



}
