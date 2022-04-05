public class Contatore 
{
    private int cont;

    public void setContToZero()
    {
        cont=0;
    }

    public void addCont()
    {
        cont++;
    }

    public void subCont()
    {
        if(cont>0)
            cont--;
        else
        {
            System.out.println("Error: negative counter");
            System.exit(0);
        }
    }

    public int getCont()
    {
        return cont;
    }
}