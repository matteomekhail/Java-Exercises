public class GiocoDelTris 
{
    private char[][] campo=new char[3][3];

    public GiocoDelTris()
    {
        for(int i=0; i<3; i++)
            for(int j=0; j<3; j++)
                campo[i][j]=' ';
    }

    public boolean verificaMossa(int x, int y)
    {
        try
        {
            if(x<0 || x>2 || y<0 || y>2)
                throw new Exception("Input non valido");
        }
        catch(Exception e)
        {
            System.out.println(e.getMessage());
            return false;
        }

        return campo[y][x]==' ';
    }

    public void inserisciMossa(char simbolo, int x, int y)
    {
        campo[y][x]=simbolo;
    }

    public void stampaCampo()
    {
        System.out.println(" " + campo[0][0] + " | " + campo[0][1] + " | " + campo[0][2] + " ");
        System.out.println("-----------");
        System.out.println(" " + campo[1][0] + " | " + campo[1][1] + " | " + campo[1][2] + " ");
        System.out.println("-----------");
        System.out.println(" " + campo[2][0] + " | " + campo[2][1] + " | " + campo[2][2] + " ");
    }

    public boolean verificaVincita()
    {
        for(int i=0; i<3; i++)
            if(campo[i][0]==campo[i][1] && campo[i][1]==campo[i][2] && campo[i][1]!=' ')
                return true;

        for(int i=0; i<3; i++)
            if(campo[0][i]==campo[1][i] && campo[1][i]==campo[2][i] && campo[1][i]!=' ')
                return true;

        if(campo[0][0]==campo[1][1] && campo[1][1]==campo[2][2] && campo[1][1]!=' ')
            return true;

        if(campo[0][2]==campo[1][1] && campo[1][1]==campo[2][0] && campo[1][1]!=' ')
            return true;

        return false;
    }
}