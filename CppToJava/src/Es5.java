public class Es5 
{
	public static void main(String[] args) 
	{
		int[] barCode={0,0,6,2,9,1,0,4,1,5,0,0,2,1,2,3,4,5,8};
		int checkDigit, somma=0;

		for(int i=barCode.length-1; i>0; i-=2)
			barCode[i]*=3;
		
		for(int i=0; i<barCode.length; i++)
			somma+=barCode[i];
		
		checkDigit=10-(somma%10);
		System.out.print(checkDigit);
	}
}