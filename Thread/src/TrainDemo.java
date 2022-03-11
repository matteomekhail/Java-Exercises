public class TrainDemo 
{
    private static final int binari=5;
    private static final int treni=100;

    public static void main(String[] args) 
    {
        Semaforo s=new Semaforo(binari);
        
        for(int i=0; i<treni; i++)
            new Treno(s, "treno "+(i + 1)).start();
    }
}
