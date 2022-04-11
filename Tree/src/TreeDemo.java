public class TreeDemo 
{
    public static void main(String[] args) 
    {
        Tree T=new Tree();

        for(int i=0; i<10; i++)
            T.aggiungi((int)(Math.random()*100+1));

        T.bfs();
    }
}