public class Buffer 
{
    public double x, y, z, t, k, a, b, c;
    
    public Buffer()
    {
        x=y=z=t=k=a=b=c=0;
    }

    public Buffer(double aa, double bb, double cc)
    {
        x=y=z=t=k=0;
        a=aa;
        b=bb;
        c=cc;

        System.out.println("I parametri valgono: a=" + a + " b=" + b + " c=" + c);
    }
}