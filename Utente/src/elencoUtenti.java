public class elencoUtenti 
{
    private utente[] elenco;
    private int dim;
    private int index=-1;

    public elencoUtenti(int size)
    {
        dim=size;
        elenco=new utente[dim];
    }

    public void insertUtente(String username, String password)
    {
        insertUtente(new utente(username, password));
    }

    public void insertUtente(utente User)
    {
        index++;
        if(index<dim)
            elenco[index]=User;
        else
        {
            int nextDim=dim*2;
            utente[] tempElenco=new utente[nextDim];

            for(int i=0; i<dim; i++)
                tempElenco[i]=elenco[i];

            tempElenco[index]=User;

            dim=nextDim;
            elenco=null;
            elenco=tempElenco;
        }
    }

    public void deleteUtente(String username, String password)
    {
        deleteUtente(new utente(username, password));
    }

    public void deleteUtente(utente User)
    {
        int i;
        for(i=0; i<=index; i++)
            if(elenco[i].equals(User))
            {
                elenco[i].setPassword("");
                elenco[i].setUsername("");
                break;
            }

        for(int j=i+1; j<=index; j++)
            elenco[j-1]=elenco[j];

        elenco[index].setPassword("");
        elenco[index].setUsername("");

        index--;
    }

    public void printElenco()
    {
        for(int i=0; i<=index; i++)
            elenco[i].getUserInfo();
    }
}