public class Ricerca extends Thread
{
    private static int contatoreAntenne=0;

    public Ricerca(int sx, int dx, Registro E, float latitudineMinima, float latitudineMassima, float longitudineMinima, float longitudineMassima)
    {
        for(int i=sx; i<dx; i++)
            if(E.getAntenna(i).getLatitudine()>=latitudineMinima && E.getAntenna(i).getLatitudine()<=latitudineMassima && E.getAntenna(i).getLongitudune()>=longitudineMinima && E.getAntenna(i).getLongitudune()>=longitudineMassima)
                contatoreAntenne++;
    }

    public int getContatore()
    {
        return contatoreAntenne;
    }
}