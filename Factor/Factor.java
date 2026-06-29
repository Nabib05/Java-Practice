

import java.util.Scanner;
public class Factor {
    public static void main(String[] args) {
        int i,n;
        Scanner scan=new Scanner(System.in);
        System.out.println("Enter the Number");
        n=scan.nextInt();
        System.out.println("Factors are");
         for(i=1;i<=n;i++)
         {
            if(n%i==0);
            {
            System.out.println(i);
            }
         }
    }
    
}
