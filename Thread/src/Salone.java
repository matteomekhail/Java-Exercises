public class Salone extends Thread 
{
    public static final int NSEDIE=5;
    public static void main(String[] args) 
    {
        BufferPC buffer=new BufferPC(NSEDIE);
        Thread Barbiere=new Thread(new Barbiere(buffer));
        Thread Cliente=new Thread(new Cliente(buffer));

        
        Barbiere.start();
        Cliente.start();
        
    }
}