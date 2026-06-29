package AllProg;

import java.util.Scanner;

public class Factorial1
{
    public static void main(String[] args) {
        
        int n,i,f=1;

        Scanner scan=new Scanner(System.in);
        System.out.println("Enter the Number");
        n=scan.nextInt();
        for(i=1;i<=n;i++)
        {
            f=f*i;
        }
        System.out.println("Factorial="+f);
    }
}
