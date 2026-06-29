package AllProg;
// largest among 3 number

import java.util.*;
class TernaryOperater 
{
    public static void main(String[] args) 
    {
        int a,b,c;
        Scanner scan=new Scanner(System.in);
        System.out.println("enter 3 Number");
        a=scan.nextInt();
        b=scan.nextInt();
        c=scan.nextInt();
        int res=(a>b)?((a>c)?a:c):((b>c)?b:c);
        System.out.println("largest number="+res);
    }
    
}
