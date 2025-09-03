public class RECURS {

    //! recursion
    public static void main(String[] args) {
        natp(20);

    }
    public static void natp(int n){
        //!Base case
        if(n==1){
            System.out.println(1);
        }
        //!recursive case
        else{
            System.out.println(n);
            natp(n-1);// is called again with updated value
        }
    }
}
