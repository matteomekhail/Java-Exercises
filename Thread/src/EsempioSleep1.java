public class EsempioSleep1 extends Thread
{
    static int tanti=2;
    static int attesa=200;
    private Thread padre;

    public EsempioSleep1()
    {
        padre=Thread.currentThread();
    }

    public void run()
    {
        for(int x=0; x<tanti; x++)
        {
            System.out.println("Nuovo thread");
            printNome();
            try
            {
                Thread.sleep(attesa);
            }
            catch(InterruptedException e)
            {
                return;
            }

            System.err.println("\n" + getName() + " finito");
        }
    }

    public void printNome()
    {
        Thread nome=Thread.currentThread();

        if(nome==padre)
            System.out.println("Thread padre");
        else
        {
            if(nome==this)
                System.out.println("Nuovo thread");
            else
                System.out.println("Thread ignoto");
        }
    }

    public static void main(String[] args) throws InterruptedException
    {
        new EsempioSleep1().start();

        for(int x=0; x<tanti; x++)
        {
            System.out.println("Main thread");
            Thread.sleep(attesa);
        }
    }
}
