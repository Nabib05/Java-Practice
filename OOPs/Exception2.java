
//Program to understand try with finally

    public class Exception2 {
    public static void main(String[] args) 
    {
        int a,b,c;
        a=10;
        b=0;
        try
        {
        c=a+b;
        System.out.println("Addition="+c);
        c=a-b;
        System.out.println("Substraction="+c);
        c=a/b;
        System.out.println("Division="+c);
        }
         catch(ArithmeticException ae)
         {
            System.out.println("----------------");
            System.out.println("Method1: It can not be deivide by 0");
            System.out.println("Method2:+ae.getMessage");
            System.out.println("Method3:"+ae);
            System.out.println("Method4:");
            ae.printStackTrace();
            System.out.println("-----------------");

         }
        c=a*b;
        System.out.println("multiplication="+c);        
        System.out.println("End of Program");       
    } 
}

