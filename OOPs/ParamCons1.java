



class Circle1{

    double r,ar;
    Circle1( double x) //Parametrized Constructor call by value
    {
        r=x;
    }
    void area()
    {
        ar=Math.PI*r*r;
        System.out.println("Area of Circle="+ar);
    }
}

public class ParamCons1 {
    public static void main(String[] args) {
      //  Circle1 ob=new Circle1(); Error

      Circle1 obj=new Circle1(8.5);
      obj.area();
    }   
}
