public class Pagamento 
{
    private float importo;
    private String valuta;

    public Pagamento()
    {
        importo=0;
        valuta="";
    }

    public Pagamento(float importo, String valuta)
    {
        this.importo=importo;
        this.valuta=valuta;
    }

    public float getImporto() 
    {
        return importo;
    }

    public String getValuta() 
    {
        return valuta;
    }

    public void setImporto(float importo) 
    {
        this.importo=importo;
    }

    public void setValuta(String valuta) 
    {
        this.valuta=valuta;
    }

    public void dettagliPagamento()
    {
        System.out.println("Importo da pagare: "+importo);
    }

    public void visualizza(){}
}
