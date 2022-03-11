public class Operazione4 extends Thread
{
    Buffer dati;

    public Operazione4(Buffer d)
    {
    }

    public void run()
    {
        dati.t=dati.y*dati.z;
        System.out.println("Ho calcolato t:" + dati.t);
    }
}
