
/**
 * Write a description of class six0 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
import java.util.Scanner;
public class six0
{
    public static void main (String [] args)
    {
     Scanner obj= new Scanner ( System.in);
     System.out.println("Please enter a number");
     int a = obj.nextInt();
     if (a%2 == 0)
     {
         System.out.println("The given number is even");
     }
     else 
     {
         System.out.println("The givenn number is odd");
     }
    }
}
