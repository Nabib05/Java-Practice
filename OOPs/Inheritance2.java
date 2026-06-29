


//WAP to create a class Dimension that contains 2 sides, and method 

class Dimension
{
    int a,b;

    void getdata(int x,int y)
    {
        a=x;
        b=y;
    }
}

class Rectangle extends Dimension
{
int ar;
void areaRect()
{
ar=a*b;
System.out.println("Area of rectangle="+ar);
}
}

class Triangle extends Dimension
{
double ar;
void areaTr()
{
ar=a*b/2.0;
System.out.println("Area of Triangle="+ar);
}
}



public class Inheritance2 {
    public static void main(String[] args) {
        Rectangle R=new Rectangle();
        Triangle T=new Triangle();
        R.getdata(8, 9);
        T.getdata(7,6);
        R.areaRect();
        T.areaTr();
    }
}
