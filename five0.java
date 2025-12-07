
/**
 * Write a description of class five0 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
import java.util.Scanner;
public class five0
{
    public static void main (String [] args)
    {
     Scanner obj=new Scanner(System.in);
     System.out.println("Please enter your marks");
     double a = obj.nextDouble();
     if (a>=40 && a<=100)
     {
         System.out.println("You have passed the exam!");
     }
     else
     {
         System.out.println("You have failed the exam");
     }
    }
}