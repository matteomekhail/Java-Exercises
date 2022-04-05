import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

@SuppressWarnings("unused")
public class Sudoku 
{
    private static final int limit=9;
    private int[][] sudoku;
    private boolean[][] sudokuCheck;
    private String save="";

    public Sudoku() 
    {
        sudoku=new int[limit][limit]; 
        sudokuCheck=new boolean[limit][limit];

        for(int i=0; i<limit; i++)
            for(int j=0; j<limit; j++)
            {
                sudoku[i][j]=0;
                sudokuCheck[i][j]=false;
            }
    }

    public Sudoku(String nomeFile)
    {
        save=nomeFile;
        sudoku=new int[limit][limit]; 
        sudokuCheck=new boolean[limit][limit];

        for(int i=0; i<limit; i++)
            for(int j=0; j<limit; j++)
            {
                sudoku[i][j]=0;
                sudokuCheck[i][j]=false;
            }
    }

    public int[][] getSudoku() 
    {
        return sudoku; 
    }

    public void aggiungiMossa(int x, int y, int value) 
    {
        if(x>=0 && x<limit && y>=0 && y<limit && value>0 && value<=limit && sudokuCheck[x][y]==false)
            sudoku[x][y]=value;
        else
            System.out.println("operazione invalida");
    }

    public void aggungiIniziali(int x, int y, int value) 
    {
        if(x>=0 && x<limit && y>=0 && y<limit && value>0 && value<=limit && sudokuCheck[x][y]==false)
        {
            sudoku[x][y]=value;
            sudokuCheck[x][y]=true;
        }
        else
            System.out.println("operazione invalida");
    }

    public void reset() 
    {
        for(int i=0; i<limit; i++)
            for(int j=0; j<limit; j++)
                if(sudokuCheck[i][j]==false)
                    sudoku[i][j]=0;
    }

    public boolean verificaSudoku() 
    {
        int x=0, y=0; 
        boolean[] verifier=new boolean[limit];

        for(int i=0; i<limit; i++) 
        {
            for(int j=0; j<limit; j++)
                verifier[j]=false; 

            for(int j=0; j<3; j++) 
            {
                for(int k=0; k<3; k++) 
                {
                    if(sudoku[x+j][y+k]==0)
                        continue;

                    if(verifier[sudoku[x+j][y+k]-1])
                        return false;

                    verifier[sudoku[x+j][y+k]-1]=true; 
                }
            }

            if(x!=6)
                x+=3;
            else 
            {
                x=0;
                y+=3;
            }
        }

        for(int i=0; i<limit; i++) 
        {
            for(int j=0; j<limit; j++)
                verifier[j]=false; 

            for(int j=0; j<limit; j++) 
            {
                if(sudoku[i][j]==0)
                    continue;

                if(verifier[sudoku[i][j]-1])
                    return false;

                verifier[sudoku[i][j]-1]=true;
            }
        }

        for(int i=0; i<limit; i++) 
        {
            for(int j=0; j<limit; j++)
                verifier[j]=false;

            for(int j=0; j<limit; j++) 
            {
                if(sudoku[j][i]==0)
                    continue;

                if(verifier[sudoku[j][i]-1])
                    return false;

                verifier[sudoku[j][i]-1]=true;
            }
        }
        return true; 
    }

    private boolean solve(int x, int y) 
    {
        if(y==9)
            return true;

        if(sudoku[x][y]!=0) 
        {
            if(x==limit-1)
                return solve(0, y+1); 
            else
                return solve(x+1, y); 
        }

        for(int i=1; i<=limit; i++) 
        {
            sudoku[x][y]=i;

            if(verificaSudoku()) 
                if(x==limit-1)
                {
                    if(solve(0, y+1))
                        return true;
                }
                else
                {
                    if(solve(x+1, y))
                        return true; 
                }
        }

        sudoku[x][y]=0;

        return false;
    }

    public void printSudoku() 
    {
        for(int i=0; i<limit; i++)
        {
            if(i!=0 && i%3==0)
                System.out.println("---------------------");

            for(int j=0; j<limit; j++)
            {   
                if(j!=0 && j%3==0)
                    System.out.print("| ");

                System.out.print(sudoku[i][j]+" ");
            }

            System.out.println();
        }
    }

    public boolean solveSudoku() 
    {
        return solve(0,0); 
    }

    public void setSudokuFromFile(int p) 
    {
        Scanner scan=null; 
        try 
        {
            scan=new Scanner(new File(save)); 
        } 
        catch(FileNotFoundException e) 
        {
            return; 
        }

        //int[][] tmp=new int[limit][limit]; 
        String temp="";

        if(p>=numberOfSudoku())
            p=numberOfSudoku()-1;

        for(int i=0; i<p*10; i++)
            temp=scan.nextLine();
        
        for(int i=0; i<limit; i++) 
        {
            temp=scan.nextLine();
            for(int j=0; j<limit; j++) 
            {
                sudoku[i][j]=Character.getNumericValue(temp.charAt(j));
                if(sudoku[i][j]!=0)
                    sudokuCheck[i][j]=true;
            }
        }
        scan.close();
    }

    public int numberOfSudoku()
    {
        if(save.equals(""))
            return -1;

        int cont=0;

        Scanner scan=null; 
        try 
        {
            scan=new Scanner(new File(save)); 
        } 
        catch(FileNotFoundException e) 
        {
            return cont;
        }

        int buff;
        while(scan.hasNextLine())
        {
            buff=scan.nextInt();
            cont++;
        }

        scan.close();
        return cont/9;
    }

    public String toString()
    {
        String temp="";

        for(int i=0; i<limit; i++)
        {
            for(int j=0; j<limit; j++)
                temp+=(Integer.toString(sudoku[i][j]) + " ");
            temp+="\n";
        }

        return temp;
    }

    public void setSudokuFile(String file)
    {
        save=file;
    }

    public int getValoreIn(int x, int y)
    {
        return (x>=0 && x<limit && y>=0 && y<limit)?sudoku[x][y]:-1;
    }
}