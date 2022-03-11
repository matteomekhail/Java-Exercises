import java.util.LinkedList;

public class BufferPC 
{
    LinkedList<Integer> coda;
    int sizeMax;

    public BufferPC(int sizeMax)
    {
        coda=new LinkedList<>();
        this.sizeMax=sizeMax;
    }

    public boolean isEmpty()
    {
        return coda.isEmpty();
    }

    public boolean isFull()
    {
        return coda.size()>=sizeMax;
    }

    public synchronized void setInfo(int info) 
    {
        while(isFull())
        {
            try
            {
                wait();
            }
            catch(InterruptedException e)
            {
                System.err.println("InterruptedException");
            }
        }

        coda.addFirst(info);
        notifyAll();
    }

    public synchronized int getInfo()
    {
        while(isFull())
        {
            try
            {
                wait();
            }
            catch(InterruptedException e)
            {
                System.err.println("InterruptedException");
            }
        }

        int info=coda.removeFirst();
        notifyAll();
        return info;
    }
}