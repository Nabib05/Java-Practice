package AllProg;
import java.util.Scanner;

public class calculation1 
{
    public static void main(String[] args) {
        
        int a,b,ch,res;
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter 2 Number");
        a=sc.nextInt();
        b=sc.nextInt();
        System.out.println("1.Addition\n 2.Substraction\n 3.Multiplication\n 4.Division\n");
        System.out.println("Enter the Choice(1 to 4)");
        ch=sc.nextInt();
        switch(ch)
        {
            case 1:
            res=a+b;
            System.out.println("Addition="+res);
            break;

            case 2:
            res=a-b;
            System.out.println("Substraction="+res);
            break;

            case 3:
            res=a*b;
            System.out.println("Multiplication="+res);
            break;

            case 4:
            res=a/b;
            System.out.println("Division="+res);
            break;

            default:
            System.out.println("Wrong choice,Try again");
        }
    }
    
}
