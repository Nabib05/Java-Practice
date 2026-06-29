




//WAP to find the factor of a number.

import java.util.Scanner;
public class Factor1 {
    public static void main(String[] args) {
        
        int n,i;
        Scanner scan=new Scanner(System.in);
        System.out.println("Enter the Number");
        n=scan.nextInt();
        System.out.println("Factors are");
        for(i=1;i<=n;i++)
        {
            if(n%i==0)
            {
                System.out.println(i);
            }
        }
    }
    
}
