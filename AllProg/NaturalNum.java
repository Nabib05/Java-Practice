package AllProg;


import java.util.Scanner;
public class NaturalNum {
    public static void main(String[] args) {
        
        int i,n,even=0,odd=0;

        Scanner scan=new Scanner(System.in);
        System.out.println("Enter the Number");
        n=scan.nextInt();
        System.out.println("Natural Number");
        for(i=1;i<=n;i++)
        {
            System.out.println(i);
            if(i%2==0)
            even=even+i;
            else
            odd=odd+i;
        }
        System.out.println("Sum of even number="+even);
        System.out.println("Sum of odd number="+odd);
    }
    
}
