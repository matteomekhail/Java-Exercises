import java.util.Scanner;
public class Es14 
{
    public static final int N=5, M=6;
    public static void main(String[] args)
    {
        Scanner cin=new Scanner(System.in);
        String Day;
        String Subject;
        //String[] Subjects={"Tele","Info","Sist","Tpss","Moto","Stor","Ingl","Mate","Ital"};
        String[][] table={{"Lune", "Mart", "Merc", "Giov", "Vene", "Saba"},
                            {"Tele", "Sist", "Stor", "Mate", "Tpss", "Tele"},
                            {"Info", "Sist", "Ingl", "Mate", "Ital", "Ingl"}, 
                            {"Info", "Sist", "Tpss", "Moto", "Ital", "Mate"},
                            {"Info", "Info", "Tpss", "Moto", "Ingl", "Info"}};

        print(table);
        Subject=cin.next();
        printSubject(table, Subject);
        Day=cin.next();
        printDay(table, Day);
        print(table);
        cin.close();
    }

    public static void printSubject(String[][] table, String Subject)
    {
        System.out.println(Subject + ":");
        for(int i=1; i<N; i++)
        {
            for(int j=0; j<M; j++)
                if(table[i][j].equals(Subject))
                    System.out.println(table[0][j] + " - " + i + "^ Ora");
	    }
    }

    public static void printDay(String[][] Schedule, String Day)
    {
        for(int i=0; i<M; i++)
            if(Schedule[0][i].equals(Day))
            {
                for(int j=1; j<N; j++)
                    System.out.println(Schedule[j][i]);
                return;
            }
    }

    public static void print(String[][] table)
    {
        for(int i=0; i<N; i++)
        {
            for(int j=0; j<M; j++)
                System.out.print(table[i][j] + " ");
            System.out.println();
        }
    }
}