


class Dimension
{
    double ar;

    void area(double  r)
    {
        ar=Math.PI*r*r;
        System.out.println("Area of circle="+ar);
    }
    void area(int a)
    {
        ar=a*a;
        System.out.println("Area of Square="+ar);
    }
    void area(int a,int b)
    {
        ar=a*b;
        System.out.println("Area of Rectangle="+ar);
    }
    void area(int a,int b,int c)
    {
        double s=(a*b*c)/2;
        ar=Math.sqrt(s*(s-a)*(s-b)*(s-c));
        System.out.println("Area of triangle="+ar);
    }
}



public class OverlodingMethod {
    public static void main(String[] args) {
        
        Dimension D=new Dimension();
        D.area(4.4);
        D.area(6);
        D.area(2, 6);
        D.area(5, 4, 3);
    }
    
}
