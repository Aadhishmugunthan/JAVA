import java.util.*;
import java.util.Scanner;
class hello
{
   public static void main(String[] args) {
    Scanner sc= new Scanner(System.in);
    System.out.println("Enter your mark:");
    int a = sc.nextInt();
    if(a<35)
    System.out.println("your mark is fail");
   if(a>35 && a<=60)
   System.out.println("your is mark but needs improvement");
   else
   System.out.println("mark is good");
   }
}