public class Registro 
{
    private Antenna[] antenne;
    private int nuemroAntenne;

    public Registro()
    {
        nuemroAntenne=0;
        antenne=new Antenna[nuemroAntenne];
    }

    public void aggiungiAntenna(float latitudine, float longitudine, String tipo)
    {
        aggiungiAntenna(new Antenna(latitudine, longitudine, tipo));
    }

    public void aggiungiAntenna(Antenna a)
    {
        Antenna[] Temp=new Antenna[nuemroAntenne+1];

        int i;
        for(i=0; i<nuemroAntenne; i++)
            Temp[i]=antenne[i];

        Temp[i]=a;

        antenne=null;
        antenne=Temp;
        nuemroAntenne++;
    }

    public int getNumeroAntenne()
    {
        return nuemroAntenne;
    }

    public Antenna getAntenna(int nuemroAntenna)
    {
        return antenne[nuemroAntenna];
    }

    public void modificaAntenna(int nuemroAntenna, float latitudine, float longitudine, String tipo)
    {
        Antenna tmp=new Antenna(latitudine, longitudine, tipo);

        antenne[nuemroAntenna]=tmp;
    }

    public int contaAntenne(float latitudineMinima, float latitudineMassima, float longitudineMinima, float longitudineMassima)
    {
        int cont=0;

        for(int i=0; i<nuemroAntenne; i++)
            if(antenne[i].getLatitudine()>=latitudineMinima && antenne[i].getLatitudine()<=latitudineMassima && antenne[i].getLongitudune()>=longitudineMinima && antenne[i].getLongitudune()>=longitudineMassima)
                cont++;

        return cont;
    }
}
