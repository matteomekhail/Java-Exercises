public class Rettangolo 
{
    private int base;
    private int altezza;

    public Rettangolo()
    {
        altezza=base=0;
    }

    public Rettangolo(int b, int a)
    {
        base=b;
        altezza=a;

        if(a>0 && b>0)
        {
            altezza=a;
            base=b;
        }
        else
        {
            System.out.print("ERROR: negative number entered");
            System.exit(0);
        }
    }

    public void setBase(int newBase)
    {
        if(newBase>0)
            base=newBase;
        else
        {
            System.out.print("ERROR: negative number entered");
            System.exit(0);
        }
    }

    public void setAltezza(int newAltezza)
    {
        if(newAltezza>0)
            altezza=newAltezza;
        else
        {
            System.out.print("ERROR: negative number entered");
            System.exit(0);
        }
    }

    public int getArea()
    {
        return base*altezza;
    }

    public void stampa()
    {
        for(int i=0; i<altezza; i++)
        {
            for(int j=0; j<base; j++)
                System.out.print("*"); 
            System.out.println(); 
        }
    }

    public void stampaVoid()
    {
        for(int i=0; i<altezza; i++)
        {
            if(i==0 || i==altezza-1)
                for(int j=0; j<base; j++)
                    System.out.print("-");  
            else
                for(int j=0; j<base; j++)
                    if(j==0 || j==base-1)
                        System.out.print("|"); 
                    else
                        System.out.print(" "); 
            System.out.println(); 
        }
    }
}