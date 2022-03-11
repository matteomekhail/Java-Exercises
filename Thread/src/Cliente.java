public class Cliente implements Runnable
{
    BufferPC buffer;

    public Cliente(BufferPC buffer)
    {
        this.buffer=buffer;
    }

    @Override
    public void run()
    {
        while(true)
        {
            try
            {
                buffer.setInfo((int)(Math.random()));

                Thread.sleep(100);
            }
            catch(InterruptedException e)
            {}
        }
    }
}