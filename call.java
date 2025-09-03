public class call{
        public static void main(String[] args) {
            animal obj= new animal();
            System.out.println(obj.noLegs);
            obj.eat();
            obj.walk();
    
            dog obj1 = new dog();
            System.out.println(obj1.canbark);
            System.out.println(obj1.noLegs);
            obj1.eat();
            
    }
}

