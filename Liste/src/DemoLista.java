public class DemoLista 
{
    public static void main(String[] args) 
    {
        Lista L=new Lista();

        for(int i=1; i<=5; i++)
            L.pushFront(i);

        L.print();
    }
}
