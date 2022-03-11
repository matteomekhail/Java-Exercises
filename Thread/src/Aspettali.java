public class Aspettali implements Runnable
{
    String mionome;
    int tempodormi;

    public Aspettali(String chisono, int quanto)
    {
        mionome=chisono;
        tempodormi=quanto;
    }

    public void run()
    {
        try
        {
            System.out.println("Il thread "+mionome+" ora si sospende");
            Thread.sleep(tempodormi);
            System.out.println("Il thread "+mionome+" si sveglia e termina");
        }
        catch(InterruptedException e)
        {
            System.out.println(e);
        }

        return;
    }

    public static void main(String[] args) 
    {
        long start=0, stop=0, delta=0;
        int quanti=5000;

        Thread thr1=new Thread(new Aspettali("ali", quanti));
        Thread thr2=new Thread(new Aspettali("baba", quanti));

        System.out.println("Ogni thread attende "+quanti+" millisecondi");

        start=System.currentTimeMillis();

        thr1.start();
        thr2.start();

        try
        {
            thr1.join();
            thr2.join();

            stop=System.currentTimeMillis();
            System.out.println("Il main riprende l'elaborazione");
        }
        catch(InterruptedException e)
        {
            System.out.println(e);
        }

        delta=(stop-start)/1000;
        System.out.println("L'elaborazione è durata: "+delta+" secondi");
    }
}