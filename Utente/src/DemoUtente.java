public class DemoUtente 
{
    public static void main(String[] args) 
    {
        elencoUtenti elenco=new elencoUtenti(4);
        utente a=new utente("afsd", "password");

        for(int i=0; i<5; i++)
            elenco.insertUtente("ciao", "123456");

        elenco.insertUtente(a);
        elenco.printElenco();

        elenco.deleteUtente(a);
        elenco.printElenco();
    }
}