public class pattern7 {
    public static void main(String[] args) {
        
        int i,j,k;
        for(i=5;i>=1;i--)//outer loop
        {
            for(j=i;j<5;j++)//inner loop
            {
                System.out.print(" ");
            }
            for(k=1;k<i*2;k++)//inner loop
            {
                System.out.print("*");
            }
            System.out.println();

        }
    }
    
}
