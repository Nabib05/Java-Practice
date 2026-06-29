package AllProg;
//Program to find largest among 3 numbers
class Largest3
{
    public static void main(String args[]) 
    {
        int a,b,c;
        a=10;
        b=50;
        c=400;
        if(a>b && a>c)
        {
            System.out.println("Largest Number="+a);
        }
        else if(b>a && b>c)
        {
            System.out.println("Largest Number="+b);
        }
        else
        {
            System.out.println("Largest Number="+c);
        }
    }
}