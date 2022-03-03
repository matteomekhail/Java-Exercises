public class Es13
{
    public static final int BASE=6, N=3;
    public static void main(String[] args)
    {
        int cont1=0, cont2=0, cont3=0;
        int[][] M=new int[BASE*BASE*BASE][N];
        int riga=0;

        do
        {
            M[riga][0]=cont1;
            M[riga][1]=cont2;
            M[riga][2]=cont3;

            cont3++;
            if(cont3==BASE)
            {
                cont2++;
                cont3=0;
                if(cont2==BASE)
                {
                    cont2=0;
                    cont1++;
                }	
            }
            riga++;
        }while(cont1<BASE);
        
        for(int i=0; i<BASE*BASE*BASE; i++)
        {
            for(int j=0; j<N; j++)
                System.out.print(M[i][j] + " ");
            System.out.println();  
        }
    }
}
