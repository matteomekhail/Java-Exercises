import java.util.Scanner;
public class Es4 
{
	public static void main(String[] args) 
	{
		Scanner cin=new Scanner(System.in);
		System.out.print("Inserisci n: ");
		int n=cin.nextInt();
		char A='A';
		
		for(int i=0; i<n; i++)
		{
			for(int j=0; j<i+1; j++)
			{
				for(int k=0; k<i+1; k++)
					System.out.print((char)(A+i));
				System.out.println();
			}
			System.out.println();
		}
		cin.close();
	}
}