

class pattern7{
    public static void main(String args[]){
        int n=5;
        for (int i = 0; i < n*2; i++) {
            if(i<n){
            for(int j=0;j<n-i;j++){
                System.out.print("*");
            }
            for(int k=0;k<(i*2);k++){
                System.out.print(" ");
            }
            for(int l=0;l<n-i;l++){
                System.out.print("*");
            }
        }
            else{
            for(int m=0;m<=i-n;m++){
                System.out.print("*");
            }
            for(int a=0;a<(n-(i-n))*2-2;a++){
                System.out.print(" ");
            }
            for(int b=0;b<=(i-n);b++){
                System.out.print("*");
            }
            
        }
            System.out.println();
    }
    }
}