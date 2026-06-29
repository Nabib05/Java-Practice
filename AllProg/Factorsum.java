package AllProg;

import java.util.Scanner;
class Factorsum {
    
    public static void main(String[] args) {
        
        int i,n,even=0,odd=0;
        
        Scanner scan=new Scanner(System.in);
        System.out.println("Enter the Number");
        n=scan.nextInt();
        System.out.println("Factors are");
         for(i=1;i<=n;i++)
         {
            if(n%i==0);
            {
                if(i%2==0)
                even=even+i;
                else
                odd=odd+i;
            }

         }
         System.out.println("Sum of factors="+(even+odd));
         System.out.println("Sum of Even factors="+even);
         System.out.println("Sum of odd factors="+odd);
    }
    
}
