public class NumChangePyramid {
    public static void main(String[] args){
    int num =6;
    numchangePyramid(num);
}
static void numchangePyramid(int num){
        int i,j;
        int res=1;
        for(i=1; i<=num; i++){
            for(j=1; j<=i; j++){
                System.out.print(res+" ");
                res=res+1;
            }
            System.out.println();

        }
}
}
