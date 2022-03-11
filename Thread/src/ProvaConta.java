@SuppressWarnings("unused")
public class ProvaConta 
{
    public static void main(String[] args)
    {
        int n=10;
        System.out.println("-> Conta fino a " + n);

        Thread TP=new contatore(n, true);
        Thread TD=new contatore(n, false);
    }
}