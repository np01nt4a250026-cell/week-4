
/**
 * Write a description of class two here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
import java.util.Scanner;
public class two
{
    public static void main (String [] args)
    {
        Scanner obj=new Scanner(System.in);
        System.out.println("Please enter your number");
        int a = obj.nextInt();
        if (a%2 == 0)
        {
            System.out.println("The number is even");
        }
        else
        {
            System.out.println("The number is odd"); 
        }
    }
}