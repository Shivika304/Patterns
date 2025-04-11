class patttern4{
    public static void main(String args[]){
        int n=5;
        for(int i=0;i<n;i++){
            for(int j=0;j<i;j++){
                System.out.print(" ");
            }
            for(int k=1;k<=n-i;k++){
                System.out.print(k);
            }
            for(int l=n-i-1;l>0;l--)
            {
                System.out.print(l);
            }
        System.out.println();
        }
    }
}