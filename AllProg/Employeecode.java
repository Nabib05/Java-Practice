package AllProg;

import java.util.Scanner;
class Employeecode 
{
    public static void main(String[] args) 
    {
        int n;

        Scanner scan=new Scanner(System.in);
        System.out.println("Enter the Employee code");
        n=scan.nextInt();

        switch(n)
        {
            case 100:
            System.out.println("Bonus 5");
            break;

            case 200:
            System.out.println("Bonus 1");
            break;

            case 300:
            System.out.println("Bonus 2");
            break;


            case 400:
            System.out.println("Bonus 25");
            break;

            default:
            System.out.println("Invalid code");
            break;
        }

    }
    
}
