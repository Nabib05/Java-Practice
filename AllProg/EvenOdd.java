package AllProg;
import java.util.Scanner;

class EvenOdd 
{
    public static void main(String[] args) 
    {
        int a;
        Scanner scan=new Scanner(System.in);
        System.out.println("Enter a number");
        a=scan.nextInt();
        if(a%2==0)
        System.out.println("Even");
        else
        System.out.println("Odd");
        
    }
    
}
