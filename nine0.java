
/**
 * Write a description of class nine0 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
import java.util.Scanner;
public class nine0
{
  public static void main (String [] args)
  {
    Scanner obj= new Scanner (System.in);
    System.out.println("Enter the MP ");
    float mp= obj.nextFloat();
    System.out.println("Enter the categories ");
    String abc = obj.next();
    //cinvert into char from string
    char category = abc.charAt(0);
    if (category=='A')
    {
        double sp= mp-(mp*0.6);
        System.out.println("The selling price of category A is"+ sp);
    }
    else if (category=='B')
    {
        double sp= mp-(mp*0.4);
        System.out.println("The selling price of category B is"+ sp);
    }
    else if (category=='C')
    {
        double sp= mp-(mp*0.2);
        System.out.println("The selling price of category C is"+ sp);
    }
    else if (category == 'D')
    {
        double sp= mp-(mp*0.1);
        System.out.println("The selling price of category D is"+ sp);
    }
    else
    {
      System.out.println("not available");  
    }
  }
}