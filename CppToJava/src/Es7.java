public class Es7 
{
    public static final int N=10;
    public static void main(String[] args)
    {
        int[] array=new int[N];
        int temp;
        int x;

        for(int i=0; i<N; i++)
            array[i]=i;

        for(int i=0; i<N; i++)
        {
            x=(int)(Math.random()*10);
            temp=array[N-i-1];
            array[N-i-1]=array[x];
            array[x]=temp;
        }

        for(int i=0; i<N; i++)
            System.out.print(array[i] + " ");
    }
}