public class pagamentoCartaDiCredito extends Pagamento
{
    private String nomeCarta;
    private String dataDiScadanza;
    private String numeroCarta;

    public pagamentoCartaDiCredito(float importo, String valuta, String nomeCarta, String dataDiScadenza, String numeroCarta)
    {
        super(importo, valuta);
        this.nomeCarta=nomeCarta;
        this.dataDiScadanza=dataDiScadenza;
        this.numeroCarta=numeroCarta;
    }

    public void dettagliPagamento()
    {
        super.dettagliPagamento();
        System.out.println("pagato con carta di credito "+nomeCarta+" "+numeroCarta+" data di scadenza: "+dataDiScadanza);
    }

    public void visualizza() 
    {
        dettagliPagamento();
    }
}
