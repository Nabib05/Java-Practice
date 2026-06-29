import AllProg.Triangle;

class Triangle
{

    int a,b,c;
    double s,ar;

    Triangle() //Explicit Default Constructor
    {
        a=8;
        b=6;
        c=9;
        System.out.println("This is calss triangle");
    }

    void area()
    {
        s=(a+b+c)/2.0;
        ar=Math.sqrt(s*(s-a)*(s-b)*(s-c));
        System.out.println("Area of Triangle="+ar);
    }
}

public class AreaTriangle {
    public static void main(String[] args) {
        
        Triangle tr=new Triangle();
        tr.area();
    }
}
