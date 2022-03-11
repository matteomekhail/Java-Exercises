public class contaNani extends Thread
{
	public void run()
	{
		setName("setteNani");
		System.out.println(Thread.currentThread().getName());
		for(int i=0; i<7; i++)
			System.out.print((i+1) + " ");
	}
}