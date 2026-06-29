

interface Company
{
    String cname="Analyze Infotech";
    int pin=226201;//public static final
    void showdata();//public abstract
    void msg();
}

class Employee implements Company
{
    int ecode;
    String ename;
    void getEmp(int code,String name)
    {
        ecode=code;
        ename=name;
    }
        public void showdata()//override
        {
            System.out.println("Company Name\t"+cname);
            System.out.println("Pin Code\t"+pin);
            System.out.println("Employee Name\t"+ename);
            System.out.println("Employee Code\t"+ecode);
        }
        public void msg(){//override
    }
}

public class Interface1 
{
    public static void main(String[] args) {
       // Company cmp=new Company();ERROR
       Employee emp=new Employee();
       emp.getEmp(1020, "William");
       emp.showdata();
    }
    
}
