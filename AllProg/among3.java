package AllProg;
import java.util.Scanner;

class among3 
{
    public static void main(String[] args) 
    {
        int a,b,c;
        Scanner scan=new Scanner(System.in);
        System.out.println("Enter 3 Number");
        a=scan.nextInt();
        b=scan.nextInt();
        c=scan.nextInt();
        if(a>b && a>c)
        System.out.println("Largest Number" +a);
        else if(b>c)
        System.out.println("largest numbe" +b);
        else
        System.out.println("largest number" +c);
        
    }
    
}
