public class recursion {
    public static void main(String[] args) 
    {
        printfactorial(5);
    }
    public static void printfactorial(int n){
        if(n==0){
            return ;
        }
        System.out.println(n);
        printfactorial(n-1); 
    }
}
