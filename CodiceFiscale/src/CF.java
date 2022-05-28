import java.util.Scanner;

public class CF 
{
	public static void main(String[] args) 
	{
		CodiceFiscale c1=new CodiceFiscale();
		Scanner cin=new Scanner(System.in);
		
		System.out.print("Cognome: ");
		c1.setCognome(cin.nextLine());
		
		System.out.print("Nome: ");
		c1.setNome(cin.nextLine());
		
		System.out.print("Sesso di origine (M/F): ");
		c1.setSesso(cin.next().charAt(0));
		
		System.out.print("Anno: ");
		c1.setAnno(cin.nextInt());
		
		System.out.print("Mese: ");
		c1.setMese(cin.next());
		
		System.out.print("Giorno: ");
		c1.setGiorno(cin.nextInt());
				
		System.out.print("Comune: ");
		c1.setComune(cin.next());
		
		System.out.print(c1.generaCodiceFiscale());
		cin.close();
	}
}