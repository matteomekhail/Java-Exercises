public class contatore extends Thread
{
    private int massimo;
    private boolean pari;
    private Thread PID;
    private int ritardo=500;

    public contatore(int finale, boolean pari)
    {
        massimo=finale;
        this.pari=pari;
        PID=new Thread(this);
        PID.start();
    }

    public void run()
    {
        String chisono;
        chisono=Thread.currentThread().getName();

        for(int xx=0; xx<massimo; xx++)
        {
            if(pari)
                if(xx%2==0)
                    System.out.println(chisono + "-pari" + xx);
            else
                if(xx%2!=0)
                    System.out.println(chisono + "-dispari" + xx);
        }

        try
        {
            Thread.sleep(ritardo);
        }
        catch(InterruptedException e)
        {
            System.out.println(e);
        }
    }
}