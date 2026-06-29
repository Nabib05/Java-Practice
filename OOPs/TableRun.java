

//WAP to print

class Table{
    int i,n,t;

 
    Table()
    {
        i=10;
        n=5;
    }
    Table(int x,int y)
    {
        i=x;
        n=y;
    }
    Table(Table M)
    {
        i=M.i;
        n=M.n;
    }
        void putdata()
    {
        System.out.println("_____________________");
        for(i=1;i<=10;i++)
        {
            t=n*i;
            System.out.println(t);
        }
    }
    
}

public class TableRun {
    public static void main(String[] args) {
        Table ob1=new Table();
        Table ob2=new Table(10, 5);
        Table ob3=new Table(ob2);
        ob1.putdata();
        ob2.putdata();
        ob3.putdata();
    }
    
}
