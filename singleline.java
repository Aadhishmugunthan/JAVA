//! single line inheritance
public class singleline {
    public static void main(String[] args) {
        son s = new son();
        s.listen();
        s.scold();
    }
}
class father {

    void scold(){
        System.out.println("he always scolds");
    }
}
class son extends father{

    void listen(){
        System.out.println("he always cry");
    }
}
