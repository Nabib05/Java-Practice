


class Shape{
    int ar,w,h,d;

    Shape()//Default Constructor
    {
        w=2;
        h=5;
        d=8;
        System.out.println("Area of CircleShape");
    }

    Shape(int x,int y,int z)//parametrized constructor
    {
        w=x;
        h=y;
        d=z;
    }

    Shape(Shape s)//call by reference
    {
        w=s.w;
        h=s.h;
        d=s.d;
    }

    void Area()
    {
        ar=2*(w*h+h*d+d*w);
        System.out.println("Area of Shape="+ar);
    }

}

public class AreaShape {
    public static void main(String[] args) {
        Shape s1=new Shape();
        Shape s2=new Shape(9, 7, 8);
        Shape s3=new Shape(s2);
        s1.Area();
        s2.Area();
        s3.Area();
    }
}
