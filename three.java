
/**
 * Write a description of class three here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
import java.util.Scanner;
public class three
{
    public static void main (String[] args)
    {
       Scanner obj=new Scanner(System.in);
        System.out.println("Please enter your marks: ");
        double marks = obj.nextDouble(); 
        if(marks>=80 && marks <= 100)
        {
            System.out.println("Scored A grade");
        }
        else if (marks>=60)
        {
            System.out.println("Scored B grade");
        }
        else if (marks>=40)
        {
            System.out.println("Scored C grade");
        }
        else if (marks>=35)
        {
            System.out.println("Scored D grade");
        }
        else if (marks<35 && marks >=0)
        {
            System.out.println("NG");
        }
        else
        {
            System.out.println("Invalid masks");
        }
    }
}