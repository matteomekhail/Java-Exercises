public class Semaforo 
{
    private int status;

    public Semaforo(int status) 
    {
        this.status=status;
    }

    public synchronized void P() 
    {
        while(true) 
        {
            if(status>0) 
            {
                status--;
                return;
            }
            
            try 
            {
                wait();
            } 
            catch (InterruptedException e) 
            {
                System.out.println("ergota al funsiuna mia");
                return;
            }
        }
    }

    public synchronized void V() 
    {
        status++;
        notify();
    }

    public int getStatus()
    {
        return status;
    }
}
