

import java.util.Scanner;
class Number
{
    int a,b,c;

void input()
{
    Scanner scan=new Scanner(System.in);
    System.out.println("Enter the 2 Numbers");
    a=scan.nextInt();
    b=scan.nextInt();
}

void add()
{
    c=a+b;
    System.out.println("Addition="+c);
}

void multi()
{
    c=a*b;
    System.out.println("Multiplication="+c);
}
}

public class AdditionNumber {
    public static void main(String[] args) {
        Number N=new Number();
        N.input();
        N.add();
        N.multi();
    }
}
