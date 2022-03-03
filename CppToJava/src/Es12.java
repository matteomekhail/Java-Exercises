public class Es12 
{
    public static void main(String[] args)    
    {
        char[][] tris=new char[3][3];
        
        createTris(tris);
        for(int i=0; i<3; i++)
            System.out.println(tris[i]);

        System.out.println(checkTris(tris));

    }

    public static void createTris(char[][] tris)
    {
        int o=0, x=0;
        
        for(int i=0; i<3; i++)
            for(int j=0; j<3; j++)
                if((1+(int)(Math.random()*100))%2==0)
                    if(x<5)
                    {
                        x++;
                        tris[i][j]='X';
                    }
                    else
                    {
                        o++;
                        tris[i][j]='O';
                    }
                else 
                    if(o<4)
                    {
                        o++;
                        tris[i][j]='O';
                    }
                    else
                    {
                        x++;
                        tris[i][j]='X';
                    }
    }

    public static boolean checkTris(char[][] tris)
    {
        for(int i=0; i<3; i++)
            if(tris[i][0]==tris[i][1] && tris[i][1]==tris[i][2])
                return true;

        for(int i=0; i<3; i++)
            if(tris[0][i]==tris[1][i] && tris[1][i]==tris[2][i])
                return true;

        if(tris[0][0]==tris[1][1] && tris[1][1]==tris[2][2])
            return true;

        if(tris[0][2]==tris[1][1] && tris[1][1]==tris[2][0])
            return true;

        return false;
    }
}