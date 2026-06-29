



class Employee
{
    int code;
    String name;
    static int count;
    void getEmp(int c,String n)
    {
        code=c;
        name=n;
        count++;
    }
    void putEmp()
    {
        System.out.println("____________________");
        System.out.println("Employee Code\t"+code);
        System.out.println("Employee Name\t"+name);
    }
    static void showcount()
    {
        System.out.println("Total Number Employee="+count);
    }
}

public class Static1 {
    public static void main(String[] args) {
         Employee emp1=new Employee();
         Employee emp2=new Employee();
         Employee emp3=new Employee();
         emp1.getEmp(102, "William");
         emp2.getEmp(102, "Jhon");
         emp3.getEmp(102, "JamesValley");
         emp1.putEmp();
         emp2.putEmp();
         emp3.putEmp();
         Employee.showcount();
         emp2.showcount();
    }
    
}
