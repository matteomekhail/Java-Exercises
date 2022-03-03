import java.util.Scanner;
public class Es1 
{
	public static void main(String[] args)
	{
		int m, n;
		Scanner cin=new Scanner(System.in);
		System.out.print("Inserisci m: ");
		m=cin.nextInt();
		System.out.print("Inserisci n: ");
		n=cin.nextInt();
		
		System.out.print("L'mcd �: ");
		System.out.print(MCD(m,n));
		cin.close();
	}
	
	public static int MCD(int m, int n)
	{
		if(m%n==0)
			return n;
		else
			return MCD(n, m%n);
	}
}