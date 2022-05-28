public class Vendita 
{
    private String nome;
    private double prezzo;

    public Vendita() 
    {
        nome="";
        prezzo=0;
    }

    public Vendita(String nome, double prezzo) 
    {
        this.nome=nome;
        this.prezzo=prezzo;
    }

    public String getNome() 
    {
        return nome;
    }

    public double getPrezzo() 
    {
        return prezzo;
    }

    public void setNome(String nome) 
    {
        this.nome = nome;
    }

    public void setPrezzo(double prezzo) 
    {
        this.prezzo = prezzo;
    }

    public boolean equals(Vendita v)
    {
        return this.nome.equals(v.nome) && this.prezzo==v.prezzo;
    }

    public boolean uguaglianzaVendite(Vendita v)
    {
        return this.prezzo==v.prezzo;    
    }

    public boolean minoreDi(Vendita v)
    {
        return this.prezzo<v.prezzo;
    }

    public String toString()
    {
        return "Componente="+getNome()+", Prezzo e costo totale=E"+getPrezzo();
    }
}