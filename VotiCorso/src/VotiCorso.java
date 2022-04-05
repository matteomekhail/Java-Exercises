public class VotiCorso 
{
    private int N=0;
    private char[] voti={'A','B','C','D','E','F'};
    private int[] stud=new int[6];


    public void setVoti()
    {
        for(int i=0; i<stud.length; i++)
        {
            stud[i]=(int)(Math.random()*300);
            N+=stud[i];
        }   
    }

    public void readVote(char voto)
    {
        int pos=-1;
        for(int i=0; i<voti.length; i++)
            if(voti[i]==voto)
            {
                pos=i;
                break;
            }
        

        if(pos>=0)
            System.out.println("Il numero di studenti che hanno preso il voto "+ voti[pos] + " è " + stud[pos]);
        else
        {
            System.out.println("ERROR: vote given to function ins't valid");
            System.exit(0);
        }
    }

    public int getTotalVoti()
    {
        return N;
    }

    
    public void disegnaGrafici()
    {
        if(N>0)
        {
            System.out.println("Voti totali: " + N);
            for(int i=0; i<voti.length; i++)
            { 
                System.out.print("N° totale di " + voti[i] + ": " + stud[i] + " (" );
                if(getPercentualeOgniLettera(voti[i]) >= 0)
                    System.out.println(getPercentualeOgniLettera(voti[i]) + "%)");
                else
                    System.out.println("ERROR %)");   
            }
        }
        else
        {
            System.out.println("Voti totali: " + N);
            for(int i=0; i<voti.length; i++)
                System.out.print("N° totale di " + voti[i] + ": " + stud[i] + " (0%)" );
        }

        System.out.println("\n");
        System.out.println("Grafico riassuntivo:");
        System.out.println("0%   10%  20%  30%  40%  50%  60%  70%  80%  90%  100%");
        System.out.println("|    |    |    |    |    |    |    |    |    |    |");
        System.out.println("***************************************************");

        for(char j='A'; j<'G'; j++)
        {
            for(int i=0; i<(int)((getPercentualeOgniLettera(j)*50)/100); i++)
                System.out.print("*");
            if((int)((getPercentualeOgniLettera(j)*50)/100)%10!=0)
                System.out.print("*");
            System.out.println(j);
        }
    }

    public int getPercentualeOgniLettera(char letter) 
    {   
        int pos=-1;
        for(int i=0; i<voti.length; i++)
            if(voti[i]==letter)
            {
                pos=i;
                break;
            }
    
        if(pos>=0)
            return (int)((stud[pos]*100)/N);
        else
        {
            System.out.println("ERROR: vote given to function ins't valid");
            return -1;
        }
    }
}