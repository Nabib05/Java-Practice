package AllProg;

//WAP to find 1 of following operation according user's choice
//1.Area of Circle
//2.Area of Rectangle
//3.Area of Square
//4.Area of Triangle


import java.util.Scanner;

public class Area 
{
    public static void main(String[] args) {
        
        double a,b,c,s,ar;
        
        Scanner scan=new Scanner(System.in);
        System.out.println("1.Area of Circle\n 2.Area of Rectangle\n 3.Area of Square\n 4.Area of triangle\n");
        System.out.println("Enter the choice(1 to 4)");
        ch=scan.nextInt();

        switch(ch)
        {
            case 1:
            System.out.println("Enter the radius");
            a=scan.nextDouble();
            ar=Math.PI*a*a;
            System.out.println("Area of circle="+ar);
            break;

            case 2:
            System.out.println("Enter the ");
            a=scan.nextDouble();
            b=scan.nextDouble();
            ar=a*b;
            System.out.println("Area of rectangle="+ar);
            break;

            case 3:
            System.out.println("Enter side of square");
            a=scan.nextDouble();
            ar=a*a;
            System.out.println("Area of Square="+ar);
            break;

            case 4:
            System.out.println("Enter 3 side of triangle");
            a=acan.nextDouble();
            b=acan.nextDouble();
            c=acan.nextDouble();
            s=(a+b+c)/2;

        }
    }
    
}
