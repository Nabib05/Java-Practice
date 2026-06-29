package LOOPs;
public class loop85 {
    public static void main(String[] args) {
        
        int i,sum=0;
        i=2;
        while(i<=20)
        {
            i=i+1;// 2=1 error
            System.out.println(i+"+");
            sum=sum+i;
            i++;
        }
        System.out.println("\b"+sum);
    }
}
