public class pagamentoContanti extends Pagamento
{
    private float banconote;

    public pagamentoContanti(float importo, String valuta, float banconote) 
    {
        super(importo, valuta);
        this.banconote=banconote;
    }

    public void dettagliPagamento() 
    {
        super.dettagliPagamento();
        System.out.print("pagato in contanti, resto: "+(banconote-super.getImporto()));
    }

    public void visualizza() 
    {
        dettagliPagamento();
    }
}