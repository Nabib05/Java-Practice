package AllProg;
import java.util.*;
class Swap 
{
public static void main(String[] args) 
{
    
int a,b,temp;

Scanner scan=new Scanner(System.in);
System.out.println("enter a");
a=scan.nextInt();
System.out.println("enter b");
b=scan.nextInt();
temp=a;
a=b;
b=temp;
System.out.println("values after swaping");
System.out.println("a="+a);
System.out.println("b="+b);

}    
}
