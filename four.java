/**
 * Write a description of class four here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class four
{
   public static void main (System []args)
   {
       char grade = 'A';
       switch(grade)
       {
           case'A':System.out.print("Your marks is>=80");
           break;
           case'B':System.out.print("Your marks is>=60");
           break;
           case'C':System.out.print("Your marks is>=40");
           break;
           case'D':System.out.print("Your marks is>=35");
           break;
           case'F':System.out.print("You have failed");
           break;
           default:
               System.out.print("Invalid grades");
           
       }
   }
}