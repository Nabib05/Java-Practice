


class Data {
    int a,b;

    Data()
    {
        a=10;
        b=20;
        System.out.println("Data is Created");
    }
    Data(Data D)// Call by Reference Constructor
    {
        a=D.a;
        b=D.b;
        System.out.println("Duplicate Copy of Data is created");
    }

    void swap()
    {
        int temp;
        temp=a;
        a=b;
        b=temp;
    }

    void showData()
    {
        System.out.println("a="+a);
        System.out.println("b="+b);
    }

}

public class Constructor4 
{
    public static void main(String[] args) 
    {

        Data D1=new Data();
        Data D2=new Data(D1);
        D1.showData();
        System.out.println("Swaped Data");
        D1.showData();
        System.out.println("Actual Data");
        D2.showData();
    }   
}
