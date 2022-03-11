public class provaNani 
{
	public static void main(String[] args)
	{
		contaNani thr1=new contaNani();
		thr1.start();
		
		System.out.println(Thread.currentThread().getName());
	}
}
