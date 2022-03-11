public class campana implements Runnable
{
	String suono;
	int volte;
	
	public campana(String suono, int volte){
		this.suono=suono;
		this.volte=volte;
	}
	
	public void run(){
		for(int i=0; i<volte; i++)
			System.out.print((i+1) + suono + " ");
	}
}
