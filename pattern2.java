class pattern2{
    public static void main(String args[]){
        int n=6;
        for(int i=0;i<=n;i++){
            for(int j=0;j<=n-i-1;j++){
                System.out.print(" ");
            }
            for(int k=1;k<=(i*2)-1;k++){
                System.out.print("*");
            }
            System.out.println();
        }
        int p=(n/2)+1;
        for(int l=0;l<p;l++){
            for(int m=1;m<=(n*2)-1;m++){
                if(m==(int)(((n*2)-1)/2) || m==(int)(((n*2)-1)/2)+1 || m==(int)(((n*2)-1)/2)+2)
                {
                    System.out.print(" ");
                }
                else{
                System.out.print("*");
                }
            }
            System.out.println();
        }
    }
}