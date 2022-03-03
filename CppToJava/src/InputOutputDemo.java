import java.util.Scanner;
import java.io.PrintWriter;
import java.io.File;
import java.io.FileNotFoundException;

public class InputOutputDemo 
{
	public static void main(String[] args)
	{
		String nomeFile="InputOutputDemo.txt";
		
		Scanner cin=new Scanner(System.in);
		
		PrintWriter fout=null;
		try
		{
			fout=new PrintWriter(nomeFile);
		}
		catch(FileNotFoundException e)
		{
			System.out.print("Errore nell'aprire " + nomeFile);
			System.exit(0);
		}
		
		String temp;
		for(int i=0; i<3; i++)
		{
			System.out.print("Inserisci riga: ");
			temp=cin.nextLine();
			System.out.println(temp.length());
			fout.println(temp.length() + " " + temp);
		}
		
		cin.close();
		fout.close();
		
		Scanner fin=null;
		try
		{
			fin=new Scanner(new File(nomeFile));
		}
		catch(FileNotFoundException e)
		{
			System.out.print("Errore nell'aprire " + nomeFile);
			System.exit(0);
		}
		
		while(fin.hasNextLine())
			System.out.println(fin.nextLine());

		fin.close();
	}
}