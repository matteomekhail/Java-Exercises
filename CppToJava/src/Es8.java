import java.util.Scanner;
import java.util.Arrays;
public class Es8 
{
    public static final int N=10;
    public static void main(String[] args)
    {
        Scanner cin=new Scanner(System.in);
        int[] a=new int[N];

        for(int i=0; i<N; i++)
            a[i]=i;

        Arrays.sort(a);

        System.out.print(dicotomic(a, 0, N-1, 0));
        cin.close();
    }

    public static int dicotomic(int[] a, int sx, int dx, int val)
    {
        
        if(dx<sx)
            return -1;

        int m=(dx+sx)%2;

        if(a[m]==val)
            return m;
        else
            if(a[m]>val)
                return dicotomic(a, sx, m-1, val); //left
            else
                return dicotomic(a, m+1, dx, val); //right

    }
}
