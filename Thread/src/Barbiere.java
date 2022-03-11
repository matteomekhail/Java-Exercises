public class Barbiere implements Runnable
{
    BufferPC buffer;

    public Barbiere(BufferPC buffer)
    {
        this.buffer=buffer;
    }

    @Override
    public void run()
    {
        while(true)
        {
            int s=buffer.getInfo();
            System.out.println(s);

            try
            {
                Thread.sleep(s);
            }
            catch(InterruptedException e)
            {}
        }
    }
}
