public class Es15 
{
    static int esponente=0;
    public static void main(String[] args)
    {
        System.out.println(nToDec(12, 8));
    }

    public static int nToDec(int numero, int base)
    {
        return numero==0?0:numero%10*(int)(Math.pow(base, esponente++))+nToDec(numero/10, base);
    }
}
