public class Operazione3 extends Thread
{
    Buffer dati;
    private double b=3;
    private double c=3;
    private double a;

    public Operazione3(Buffer d)
    {
        dati=d;
        a=dati.c;
    }

    public void run()
    {
        dati.z=c*(a-b);
        System.out.println("Ho calcolato z:" + dati.z);
    }
}
