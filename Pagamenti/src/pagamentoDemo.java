public class pagamentoDemo 
{
    public static void main(String[] args) 
    {
        Pagamento[] p=new Pagamento[5];

        p[0]=new pagamentoCartaDiCredito(123.4F, "euro", "visa", "12/3/1231", "46557676");
        p[1]=new pagamentoContanti(123.4F, "euro", 200.0F);

        for(int i=0; i<2; i++) 
            p[i].visualizza();
    }
}