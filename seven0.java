
/**
 * Write a description of class seven0 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
import java.util.Scanner;
public class seven0
{
    public static void main (String [] args)
    {
         Scanner obj= new Scanner(System.in);
         System.out.println("Enter a number");
         double a = obj.nextDouble();
         if (a>0)
         {
             System.out.println("The number is positive");
         }
         else if (a<0)
         {
             System.out.println("The number is negative");
         }
         else 
         {
             System.out.println("The number is zero");
         }
         
    }
}