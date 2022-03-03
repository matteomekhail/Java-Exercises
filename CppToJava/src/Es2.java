import java.util.Scanner;
public class Es2 
{
	public static void main(String[] args)
	{
		Scanner cin=new Scanner(System.in);
		int n;
		n=cin.nextInt();
		int x=0;
		
		while(n!=0)
		{
			x+=(n%10);
			n/=10;
		}
		
		System.out.print("La somma �: ");
		System.out.print(x);
		cin.close();
	}
}