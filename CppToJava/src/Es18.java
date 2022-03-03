import java.io.PrintWriter;
import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;

public class Es18 
{
	public static void main(String[] args) 
	{
		String nomeF1="Es18.txt";
		Scanner f1=null;
		try 
        {
            f1=new Scanner(new File(nomeF1));
        } 
        catch(FileNotFoundException e) 
        {
            System.out.println("Errore nell'apertura del file " + nomeF1);
            System.exit(0);
        }
		
		String nomeF2="traduzione.txt";
		PrintWriter fout=null;
        try
        {
            fout=new PrintWriter(nomeF2);
        }
        catch(FileNotFoundException e)
        {
            System.out.println("Errore nell'arire il file " + nomeF2);
            System.exit(0);
        }
        
        String temp;
		while(f1.hasNext())
		{
			temp=f1.next();
			fout.print(trad(temp) + " ");
		}
		f1.close();
		fout.close();		
	}
	
	public static String trad(String parola)
	{
		String pTradotta=parola;
		String vocabolario="Vocabolario.txt";
		Scanner vocab=null;
		try 
        {
            vocab=new Scanner(new File(vocabolario));
        } 
        catch(FileNotFoundException e) 
        {
            System.out.println("Errore nell'apertura del file " + "main.cpp");
            System.exit(0);
        }
		
		String temp;
		while(vocab.hasNext())
		{
			temp=vocab.next();
			if(temp.equals(parola))
				return vocab.next();
			temp=vocab.next();
		}
		
		return pTradotta;
	}
}