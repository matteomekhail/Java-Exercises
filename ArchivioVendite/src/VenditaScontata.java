public class VenditaScontata extends Vendita
{
    private double sconto;

    public VenditaScontata(double sconto) 
    {
        this.sconto=sconto;
    }

    public VenditaScontata(String nome, double prezzo, double sconto) 
    {
        super(nome, prezzo);
        this.sconto=sconto;
    }

    public double getSconto() 
    {
        return sconto;
    }

    public void setSconto(double sconto) 
    {
        this.sconto=sconto;
    }

    public String toString()
    {
        return "Componente="+getNome()+", Prezzo=E"+getPrezzo()+", Sconto=E"+getSconto()+"%";
    }

    public double totale()
    {
        double x=(getPrezzo()/100)*sconto;
        return getPrezzo()-x;
    }
}