public class provaNani2 
{
	public static void main(String[] args) 
	{
		Thread thr1=new contaNani2("Topolino");
		Thread thr2=new contaNani2("Pippo");
		thr1.start();
		thr2.start();
	}

}