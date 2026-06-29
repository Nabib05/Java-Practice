package AllProg;
//WAP to input 2 number and find 1 of following operation according user's choice

//1.Addition
//2.Substraction
//3.Multiplication
//4.Division

import java.util.Scanner;
class calculation 
{
    public static void main(String[] args) 
    {
       /* int a,b,res,ch;
        Scanner scan=new Scanner(System.in);
        System.out.println("Enter 2 Number");
        a=scan.nextInt();
        b=scan.nextInt();
        System.out.println("1.Addition\n2.Substraction\n"+"2.Multiplication\n4.Division");
        System.out.println("Enter the choice(1 to 4)");
        ch=scan.nextInt();
        switch(ch)
        {
            case 1:
            {
                res=a+b;
                System.out.println("Addition="+res);
                break;
            }
            case 2:
            {
                res=a-b;
                System.out.println("Substraction="+res);
                break;
            }
            case 3:
            {
                res=a*b;
                System.out.println("Multiplication="+res);
                break;
            }
            case 4:
            {
                res=a/b;
                System.out.println("Division="+res);
                break;
            }
            default:
            {
                System.out.println("Wrong choice,Try again");
            }
        }

        
    }
    
}





int a,b,ch,res;
Scanner scan=new Scanner(System.in);
System.out.println("Enter 2 Number");
a=scan.nextInt();
b=scan.nextInt();
System.out.println("1.Addition\n 2.Multiplication\n 3.Subtraction\n 4.Division");
System.out.println("Enter the choice(1 to 4)");
ch=scan.nextInt();
switch(ch)
{

   case 1:
   {
    res=a+b;
    System.out.println("Addition="+res);
    break;
   }
   case 2:
   {
    res=a*b;
    System.out.println("Multiplicatin="+res);
    break;
   }
   case 3:
   {
    res=a-b;
    System.out.println("Substraction="+res);
    break;
   }
   case 4:
   {
    res=a/b;
    System.out.println("Division="+res);
    break;
   }
   default :
   {
    System.out.println("Invalid choice,please try again");
   }

}

}
}*/

int a,b,ch,res;
Scanner scan=new Scanner(System.in);
System.out.println("Enter 2 Number");
a=scan.nextInt();
b=scan.nextInt();
System.out.println("1.Addition\n 2.Division\n 3.Multiplication\n 4.Substraction\n");
System.out.println("Enter the choice");
ch=scan.nextInt();
switch(ch)
{
    case 1:
    {
        res=a+b;
        System.out.println("Addition="+res);
        break;
    }
    case 2:
    {
        res=a/b;
        System.out.println("Division="+res);
        break;
    }
    case 3:
    {
        res=a*b;
        System.out.println("Multiplication="+res);
        break;
    }
    case 4:
    {
        res=a-b;
        System.out.println("Substraction="+res);
        break;
    }
    default:
    {
        System.out.println("Wrong choice,pleas try again");
    }

}
    }

}
