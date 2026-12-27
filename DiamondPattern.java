public class DiamondPattern {
    public static void main(String[] args) {
        int  num= 5;
        diamond(num);
    }
    static void diamond(int num){
        int i,j;
        for(i=1; i<=num; i++){
            for(j=1; j<=num-i; j++){
                System.out.print("-");
            }
            for(j=1; j<=2*i-1; j++){
                System.out.print("*");
            }
            System.out.println();
        }
        for(i=num-1; i>=1; i--){
            for(j=1; j<=num-i; j++){
                System.out.print("_");
            }
            for(j=1; j<=2*i-1; j++){
            System.out.print("*");
        }
        System.out.println();

    }
}
}

