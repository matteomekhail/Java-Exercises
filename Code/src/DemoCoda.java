public class DemoCoda 
{
    public static void main(String[] args) 
    {
        Coda Q=new Coda();

        for(int i=0; i<5; i++) 
            Q.enque(i);

        while(!Q.empty())
        {
            System.out.println(Q.size());
            Q.deque();
        }
    }
}
