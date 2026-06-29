package AllProg;

import java.util.Scanner;

class Small 
{
    public static void main(String[] args) 
    {
        int a,b,c;

        Scanner scan=new Scanner(System.in);
        System.out.println("Enter 3 Number");
        a=scan.nextInt();
        b=scan.nextInt();
        c=scan.nextInt();
        if(a<b && a<c)
        {
        System.out.println("Smallest Number="+a);
        }
        else if(b<c)
        {
            System.out.println("Smallest Number="+b);
        }
        else
        {
            System.out.println("Smallest Number="+c);
        }
        
    }
    
}
