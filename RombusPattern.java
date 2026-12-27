public class RombusPattern {
    public static void main(String[] args){
        int num=6;
        rombus(num);
    }
    static void rombus(int num){
        int i,j;
        for(i=1; i<=num; i++){
            for(j=num-1; j>=i; j--){
                System.out.print(" ");
            }
            for(j=1; j<=num; j++){
                System.out.print("*");
            }
            System.out.println();
        }
        for(i=1; i<=num; i++){
            for(j=1; j<=i; j++){
                System.out.print(" ");
            }
            for(j=1; j<=num; j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }

}
