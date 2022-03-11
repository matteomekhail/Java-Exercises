public class RegistroTest 
{
    public static void main(String[] args) 
    {
        Registro Elenco=new Registro();

        for(int i=0; i<2000; i++)
        {
            Elenco.aggiungiAntenna((float)(Math.random()*180-90), (float)(Math.random()*360-180), "ciao");
            //System.out.println(i);
        }

        //for(int i=0; i<10000; i++)
            //System.out.println(Elenco.getAntenna(i).getLatitudine() + " " + Elenco.getAntenna(i).getLongitudune() + " " + Elenco.getAntenna(i).getTipo());

        float longitudineMinima=-45;
        float longitudineMassima=+45;
        float latitudineMinima=-145;
        float latitudineMassima=+145;


        System.out.println(Elenco.contaAntenne(longitudineMinima, longitudineMassima, latitudineMinima, latitudineMassima));

        Ricerca thr1=new Ricerca(0, 1000, Elenco, longitudineMinima, longitudineMassima, latitudineMinima, latitudineMassima);
        Ricerca thr2=new Ricerca(1001, 2000, Elenco, longitudineMinima, longitudineMassima, latitudineMinima, latitudineMassima);

        double start=System.currentTimeMillis(); 

        thr1.start();
        thr2.start();

        try{thr1.join();}
        catch(InterruptedException e){System.out.println("Errore thr1");}
        try{thr2.join();}
        catch(InterruptedException e){System.out.println("Errore thr2");}

        double finish=System.currentTimeMillis(); 

        System.out.println(thr1.getContatore());

        System.out.println("tempo impiegato: " + (finish-start));
    }    
}