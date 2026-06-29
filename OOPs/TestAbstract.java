


abstract class Company4
{
    String cname;
    void getcmp(String str)
    {
        cname=str;
    }
    abstract void showInfo();
}

class Employee extends Company4
{
    String ename;
    void getEmp(String str)
    {
        ename=str;
    }

    void showInfo()//Override
    {
        System.out.println("Company Name\t"+cname);
        System.out.println("Employee Name\t"+ename);
    }
}


class TestAbstract {
    public static void main(String[] args) {
        //Company com=new Company()  ERROR   abstract class ka object nhi banta h 
        Employee em=new Employee();
        em.getcmp("Nabib Shekh");
        em.getEmp("William");
        em.showInfo();
    }
    
}
