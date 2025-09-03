public class laptop {
    int price;
    String brand;
    String proc;
    int model;

    public static void main(String[] args) 
    {
        laptop l1=new laptop();
        l1.price=40000;
        l1.model=2012;
        laptop l2=new laptop();
        l2.brand="dell";
        l2.model=2023;
        System.out.println(l2.model);
    }
    
}
