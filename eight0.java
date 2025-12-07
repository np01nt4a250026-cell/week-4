
/**
 * Write a description of class eight0 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
import java.util.Scanner;
public class eight0
{
    public static void main (String [] args)
    {
      Scanner obj= new Scanner (System.in);
      System.out.println("Please enter a number");
      int a = obj.nextInt();
      if ( a%3==0)
      {
          if (a%5==0)
          {
              System.out.println("The number is both divisible by 5 and 3");
          }
          else
          {
              System.out.println("The number is only divisible by 3");
          }
      }
      else
      {
          System.out.println("The number is not divisile by both number");
      }
    }
}