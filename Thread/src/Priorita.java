public class Priorita extends Thread 
{
    private String chisono;

    private Priorita(String nome)
    {
        setChisei(nome);
    }

    public String getChisei()
    {
        return chisono;
    }

    public void setChisei(String nome)
    {
        chisono=nome;
    }

    public void run()
    {
        int conta=0;

        while(conta++<5000000)
            if(conta%1000000==0)
                System.out.println("Thread #" + chisono + ", conta=" + conta);

        Thread.yield();
    }

    public static void main(String[] args)
    {
        Thread TA=new Priorita("IMPORTANTE (10)");
        Thread TB=new Priorita("poco importante");

        TA.setPriority(Thread.MAX_PRIORITY);
        TB.setPriority(Thread.MIN_PRIORITY);

        TA.start();
        TB.start();
    }
}