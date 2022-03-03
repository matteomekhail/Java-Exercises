public class Es11 
{
    public static final int N=3;
    public static void main(String[] args)
    {
        int[][] m={{8,1,6},{3,5,7},{4,9,2}};

        System.out.print(isMagic(m));
        
    }

    public static boolean isMagic(int[][] M)
    {
        int col, rig, D1=0, D2=0;

        for(int i=0; i<N; i++)
        {
            D1+=M[i][i];
            D2+=M[i][N-1-i];
        }
        if(D1!=D2)
            return false;

        for(int i=0; i<N; i++)
        {
            col=0;
            rig=0;
            for(int j=0; j<N; j++)
            {
                rig+=M[i][j];
                col+=M[j][i];
            }
            if(col!=rig)
            return false;
        }
        return true;
    }
}
