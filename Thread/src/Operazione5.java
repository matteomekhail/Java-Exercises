public class Operazione5 extends Thread
{
    Buffer dati;

    public Operazione5(Buffer d)
    {
    }

    public void run()
    {
        dati.k=dati.x+dati.t;
        System.out.println("Ho calcolato k:" + dati.k);
    }
}
