package AllProg;
public class Arraypasitive {
    public static void main(String[] args) {
        
        int ar[]={10,-20,30,-40,50,-60,-70,80,90,-100};
        int ps=0,ns=0;
        for(int value:ar)
        {
            System.out.println(value);
            if(value>0)
            
                ps=ps+value;
            else
                ns=ns+value; 
        }
        System.out.println("Sum of +ive Elemnets="+ps);
        System.out.println("Sum of -ive Elemnets="+ns);
    }
    
}
