public class IfEx {
    public static void main(String[] args) {
        boolean aram = true;
        boolean upsc = true;
        boolean tnpsc = false;

        if (aram) {
            System.out.println("Welcome to aram");

            if (upsc) {
                System.out.println("The cost is 10000");
            } else if (tnpsc) {
                System.out.println("The cost is 2000");
            } else {
                System.out.println("Thanks for visiting");
            }
        } else {
            System.out.println("Not eligible for aram");
        }
    }
}

