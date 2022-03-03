public class Es3 
{
    public static void main(String[] args)
    {
        int dec=10;

        while(dec>0)
        {
            System.out.print(dec%2);
            dec/=2;
        }
        
        System.out.println();
        dec=10;

        while(dec>0)
        {
            System.out.print(dec%8);
            dec/=8;
        }
    }
}