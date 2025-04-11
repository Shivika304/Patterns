import java.util.*;
class pattern10 {
    public static void main(String args[]){
        int n=3;
        for(int i=1;i<=n;i++){
            for(int j=1;j<=(n*n);j++){
                if((i+j)%4==0 || j%4==0 && i==2 ){
                    System.out.print("*");
                }
                else{
                    System.out.print(" ");
                }
            }
        System.out.println();
        }
    }
}
//      *   *
//     * * * *
//    *   *   *
