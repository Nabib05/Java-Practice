package AllProg;

import java.util.Scanner;

class SecondLargest {
    public static void main(String[] args) 
    {
        int a,b,c;

        Scanner scan=new Scanner(System.in);
        System.out.println("Enetr 3 Numbers");
        a=scan.nextInt();
        b=scan.nextInt();
        c=scan.nextInt();
            if(a>b && a>c)
            {
                if(b>c)
                System.out.println("2nd Largest="+b);
                else
                System.out.println("2nd Largest="+c);
            }
            else if(b>c)
            {
                if(a>c)
                System.out.println("2nd largest="+a);
                else
                System.out.println("2nd largest="+c);

            }
            else
            {
                if(a>b)
                System.out.println("2nd Largest="+a);
                else
                System.out.println("2nd largest="+b);
            }
        
    }
    
}
