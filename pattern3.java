class pattern3{
    public static void main(String args[]){
        int n=5;
        for(int i=0;i<=n;i++){
            for(int j=0;j<=n-i-1;j++){
                System.out.print(" ");
            }
            for(int k=1;k<=i;k++){
                System.out.print(""+k);
            }
            for(int l=i-1;l>=1;l--){
                System.out.print(""+l);
            }
            System.out.println();
        }
    }
}