

class pattern1{
    public static void main(String args[]){
        int n=5;
        for (int i = 0; i < n; i++) {
            for(int j=0;j<n-i;j++){
                System.out.print(" ");
            }
            for(int k=0;k<=i;k++){
                System.out.print("*");
            }
            for(int l=0;l<i;l++){
                System.out.print("*");
            }
            System.out.println();
        }
        for(int a=0;a<n-1;a++){
            for(int b=0;b<=a+1;b++){
                System.out.print(" ");
            }
            for(int c=1;c<=n-a-1;c++){
                System.out.print("*");
            }
            for(int d=0;d<=n-a-3;d++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
}