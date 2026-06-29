// // // import java.util.Scanner;
// // // class Circle
// // // {
// // //     double r,ar,cr; //There are instance variable
// // //     void input() //x is local Variable
// // //     {
// // //         Scanner scan=new Scanner(System.in);
// // //         System.out.println("Enter the Radius");
// // //         r=scan.nextDouble();
// // //     }
// // //     void area()
// // //     {
// // //         ar=Math.PI*r*r;
// // //         System.out.println("Area of Circle="+ar);
// // //     }
// // //     void circum()
// // //     {
// // //         cr=2*Math.PI*r;
// // //         System.out.println("Area of Circumference="+cr);
// // //     }
// // // }

// // // public class RunCircle {
// // //     public static void main(String[] args) 
// // //     {
// // //         Circle obj=new Circle();
// // //         obj.input();
// // //         obj.area();
// // //         obj.circum();
// // //     }
// // // }

// // class Circle{
// //     double r,ar,cr;
// //     void getdata(double x)
// //     {
// //         r=x;
// //     }
// //     void area()
// //     {
// //         ar=Math.PI*r*r;
// //         System.out.println("Area of circle="+ar);
// //     }
// //     void circum()
// //     {
// //     cr=2*Math.PI*r;
// //     System.out.println("Area of circumference="+cr);
// //     }
// // }

// // public class RunCircle
// // {
// //     public static void main(String[] args) {
        
// //         Circle obj=new Circle();
// //         obj.getdata(10);
// //         obj.area();
// //         obj.circum();

// //     }
// // }


// import java.util.Scanner;
// class Circle{
//     double r,ar,cr;
//     void getradius(double x)
//     {
//         r=x;
//     }
//     void area()
//     {
//         ar=Math.PI*r*r;
//         System.out.println("Area of Circle="+ar);
//     }
//     void circum()
//     {
//         cr=2*Math.PI*r;
//         System.out.println("Area ofCircumference="+cr);
//     }
// }

// public class RunCircle
// {
//     public static void main(String[] args) {
//         Circle obj=new Circle();
//         obj.getradius(25);
//         obj.area();
//         obj.circum();
//     }
// }



class Circle{
    double r,ar,cr;
    void getradius(double x)
    {
        r=x;
    }
    void area()
    {
        ar=Math.PI*r*r;
        System.out.println("Area of Circle="+ar);
    }
    void circum()
    {
        cr=2*Math.PI*r;
        System.out.println("Area of Circumference="+cr);
    }
}

public class RunCircle{
    public static void main(String[] args) {
        Circle obj=new Circle();
        obj.getradius(15);
        obj.area();
        obj.circum();
    }
}