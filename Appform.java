public class Appform {//! class
    String country;
    int model;

    public void Display(){//! Private can used instead public for not accessible to different class
        System.out.println(country);
        System.out.println(model);
    }
    public void setvalues(String str,int num){
        country=str;
        model=num;


    }
    public void disp(){
        System.out.println(country);
    }
    public int getv(){
       return model;
  
    }
   
    public static void main(String[] args) {
        Appform Aadhish= new Appform();//! Here Aadhish is the OBJECT 
       Aadhish.setvalues("India", 2002);
        Aadhish.disp();
        Aadhish.Display();
       
        Appform Fb=new Appform();
        Fb.setvalues("USA",2009);
        Fb.disp();
        Fb.Display();
        int m=Fb.getv();
        System.out.println(m + " is a new name");
       
    }
     
}
