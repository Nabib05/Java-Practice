package AllProg;

import java.util.Scanner;

public class day2 
{
    public static void main(String[]args)
    {
        int a;
        
        Scanner scan=new Scanner(System.in);
        System.out.println("Enter the number according to week days \n to know the excat day!!");
        a=scan.nextInt();

        switch(a)
        {
             case 1:
             System.out.println("Sunday");
             break;

            
             case 2:
             System.out.println("Monday");
             break;


             case 3:
             System.out.println("Tuesday");
             break;

             case 4:
             System.out.println("Wednesday");
             break;

             case 5:
             System.out.println("Thursday");
             break;

             case 6:
             System.out.println("Friday");
             break;

             case 7:
             System.out.println("Saturday");
             break;

             default:
             System.out.println("The input data is invalid");
        }
    }
    
}
