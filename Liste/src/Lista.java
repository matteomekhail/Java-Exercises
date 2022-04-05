public class Lista 
{
    private class Nodo
    {
        private int info;
        private Nodo next;

        public Nodo(int info, Nodo next)
        {
            this.info=info;
            this.next=next;
        }
    }

    private Nodo Testa;

    public Lista()
    {
        Testa=null;
    }

    public void pushFront(int info)
    {
        Nodo app=new Nodo(info, Testa);
        Testa=app;
    }

    public void print()
    {
        Nodo temp=Testa;

        while(temp!=null)
        {
            System.out.println(temp.info + " ");
            temp=temp.next;
        }
    }
}