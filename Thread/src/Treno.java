public class Treno extends Thread 
{
    private final Semaforo s;

    public Treno(Semaforo s, String name)
    {
        super(name);
        this.s=s;
    }

    @Override
    public void run() 
    {
        try 
        {
            sleep((long)(Math.random() * 3000 + 1000));
        }
        catch(InterruptedException e) 
        {
            return;
        }
        
        s.P();
        long tempo=(long)(Math.random()*3000+1000);
        
        System.out.println("Sono il "+getName()+", aspetto per "+tempo/1000+" second"+(tempo/1000>1?"i":"o"));
        try 
        {
            sleep(tempo);
        } 
        catch(InterruptedException e) 
        {
            s.V();
            System.out.println("Sono il "+getName()+", lascio la stazione");
            return;
        }
        
        s.V();
        System.out.println("Sono il "+getName()+", lascio la stazione");
    }
}
