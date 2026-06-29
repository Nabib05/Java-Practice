package LOOPs;
public class loop86 {
    public static void main(String[] args) {
        
        int i,term,sum=0;
        i=term=2;
        while(i<=99)
        {
            term=term+2;      //[i value write krne pe error ho ja raha h]
            System.out.println(term+"+");
            sum=sum+term;
            i++;
        }
        System.out.println("\b"+sum);
    }
    
}
