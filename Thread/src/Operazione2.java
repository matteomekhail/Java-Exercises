public class Operazione2 extends Thread
{
    Buffer dati;
    private double b=2;
    private double c=2;
    private double a;

    public Operazione2(Buffer d)
    {
        dati=d;
        a=dati.b;
    }

    public void run()
    {
        dati.y=c*(a-b);
        System.out.println("Ho calcolato y:" + dati.y);
    }
}
