public class HollowHourglass {
    public static void main(String[] args) {
        int num=6;
        hollowHourglass(num);

    }
    static void hollowHourglass(int num){
        int i,j;
        for(i=1; i<=num; i++){
            for(j=1; j<i; j++){
                System.out.print(" ");
            }
            for(j=num; j>=i; j--){
               //System.out.print("* ");
                if(i==1||j==num||j==i){
                   System.out.print(" *");
               }else {
                  System.out.print("  ");
                }
            }
            System.out.println();
        }

        for(i=num-1; i>=1; i--){
            for(j=1; j<i; j++){
                System.out.print(" ");
            }
            for(j=i; j<=num; j++){
                //System.out.print("* ");
                if(i==1||j==i||j==num){
                    System.out.print(" *");
                }else{
                System.out.print("  ");
                }
            }
            System.out.println();
        }
    }
}
