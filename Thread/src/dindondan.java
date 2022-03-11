public class dindondan 
{
    public static void main(String[] args)    
    {
        Runnable cam1=new campana("din", 5);
        Thread thr1=new Thread(cam1);
        thr1.start();

        Thread thr2=new Thread(new campana("don", 5));
        thr2.start();

        new Thread(new campana("dan", 5)).start();
    }
}
