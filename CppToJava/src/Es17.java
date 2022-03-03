import java.io.PrintWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Es17 
{
    public static void main(String[] args)
    {
        String s="";
        Scanner fin=null;
        try 
        {
            fin=new Scanner(new File("main.cpp"));
        } 
        catch(FileNotFoundException e) 
        {
            System.out.println("Errore nell'apertura del file " + "main.cpp");
            System.exit(0);
        }

        PrintWriter fout=null;
        try
        {
            fout=new PrintWriter("es17.txt");
        }
        catch(FileNotFoundException e)
        {
            System.out.println("Errore nell'arire il file");
            System.exit(0);
        }

        int pos;
        while(fin.hasNextLine())
        {
            s=fin.nextLine();
            pos=s.indexOf("//");
            if(pos>-1)
            {
                s=s.substring(0, pos);
                System.out.println(s);
                
            }
            if(pos!=0)
                fout.println(s);
        }

        fin.close();
        fout.close();
    }
}
