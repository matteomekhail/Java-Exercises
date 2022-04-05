import java.util.Scanner;

public class DemoSudoku 
{
    public static void main(String[] args) 
    {
        Sudoku babba=new Sudoku("sudoku.txt");
        Scanner input=new Scanner(System.in);

        babba.setSudokuFromFile(15);
        babba.solveSudoku();
        babba.printSudoku();

        input.close();
    }
}