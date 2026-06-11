class RecursionFibonacciEx{
    public static int fib(int n){
        //base case
        
        if(n==0 || n==1){
            return n;
        }
        // recursive call
        else{
            return fib(n-2)+fib(n-1) ;
        }
    }
    public static void main(String args[]){
        int n=6;
        for( int i=0;i<=n;i++){
        System.out.print(fib(i));
    }
    }
}