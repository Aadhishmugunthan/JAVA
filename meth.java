public class meth {
    public static void main(String[] args) {
        int res=add(10,20);
        res=res*10;
        System.out.println(res);
        //System.out.println(add(10,20));
        System.out.println("a is printed");
    }
    public static int add(int a,int b){
        
        int c=a+b;
        //System.out.println(c);
        return c;
    }
}
