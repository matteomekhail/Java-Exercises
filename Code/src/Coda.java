public class Coda 
{
	private class Nodo
	{
		private int info;
		private Nodo next;

		public Nodo(int info, Nodo next)
		{
			this.info=info;
			this.next=next;
		}
	}

	private Nodo Testa;
	private Nodo Coda;

	public Coda()
	{
		Testa=Coda=null;
	}

	public boolean empty()
	{
		return Coda==Testa;
	}

	public int size()
	{
		int cont=0;
		Nodo temp=Testa;

		while(temp!=null)
		{
			temp=temp.next;
			cont++;
		}

		return cont;
	}

	public void print()
	{
		Nodo temp=Testa;

		while(temp!=null)
		{
			System.out.print(temp.info + " ");
			temp=temp.next;
		}
	}

	public int front()
	{
		return Testa.info;
	}

	public int back()
	{
		return Coda.info;
	}

	public void enque(int info)
	{
		Nodo app=new Nodo(info, Testa);

		if(Testa==null)
		{
			app.next=Testa;
			Testa=app;
		}
		else
		{
			app.next=null;
			Coda.next=app;
		}

		Coda=app;
	}

	public void deque()
	{
		Testa=Testa.next;
	}
}