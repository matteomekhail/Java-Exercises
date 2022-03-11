import java.util.Scanner;

public class Esempio1 
{		//classe che testa il funzionamento dei thread
	public static void main (String [] args) 
	{
		Scanner input=new Scanner(System.in);
		Thr T1 = new Thr();
		Thr T2 = new Thr();

		System.out.println("Inserisci prima lettera: ");
		T1.setLetter(input.next().charAt(0));

		System.out.println("Inserisci seconda lettera: ");
		T2.setLetter(input.next().charAt(0));
		
		T1.start();
		T2.start();
		input.close();
	}
}