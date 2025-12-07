
/**
 * Write a description of class ten0 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
import java.util.Scanner;
public class ten0
{
   public static void main (String[]args)
   {
      Scanner obj= new Scanner (System.in);
      System.out.println("Enter the MP ");
    float mp= obj.nextFloat();
    System.out.println("Enter the categories ");
    String abc = obj.next();
    char category = abc.charAt(0);
    switch(category)
    {
        case 'A' : 
            double sp= mp-(mp*0.6);
            System.out.println("The selling price of category A is"+ sp);
            break;
        
        case 'B' :
            double sp1= mp-(mp*0.4);
            System.out.println("The selling price of category B is"+ sp1);
            break;
        case 'C':
            double sp2= mp-(mp*0.2);
            System.out.println("The selling price of category C is"+ sp2);
            break;
        case 'D':
            double sp3= mp-(mp*0.1);
            System.out.println("The selling price of category D is"+ sp3);
            break;
    }
    
   }
}