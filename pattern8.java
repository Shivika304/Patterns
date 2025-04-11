public class pattern8{
    public static void main(String[ ]args ){
        int n=5,size=(n*2)-1;
        int result;
        for(int i=0;i<(n*2)-1;i++){
                for(int j=0;j<(n*2)-1;j++){
                    result=Math.min(Math.min(i,j),Math.min((size-i-1),(size-j-1)));
                    System.out.print(n-result);
                }
            
            
            System.out.print("\n");
        }
    }
    }
