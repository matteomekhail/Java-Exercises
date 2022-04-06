public class ComboBox 
{
	private class Nodo
	{
		private String info;
		private Nodo next;
		private Nodo prev;

		public Nodo(String info, Nodo next, Nodo prev)
		{
			this.info=info;
			this.next=next;
			this.prev=prev;
		}
	}

	private Nodo Testa;
	private Nodo Coda;
	private Nodo Questo;

	public ComboBox()
	{
		Testa=Coda=Questo=null;
	}

	public void enque(String info)
	{
		Nodo app=new Nodo(info, Testa, Coda);
		Questo=Testa;

		if(Testa==null)
		{
			app.next=Testa;
			app.prev=null;
			Testa=app;
		}
		else
		{
			app.next=null;
			app.prev=Coda;
			Coda.next=app;
		}

		Coda=app;
	}

	public void print()
	{
		Nodo temp=Testa;

		while(temp!=null)
		{
			System.out.println(temp.info + " ");
			temp=temp.next;
		}
	}

	public String autocomplete(String info)
	{
		Nodo temp=Testa;

		while(temp!=Coda)
		{
			if(temp.info.startsWith(info))
			{
				Questo=temp;
				return temp.info;
			}
			
			temp=temp.next;
		}

		return "";
	}

	public String move(char pos)
	{
		if(pos=='g')
			if(Questo.next!=null)
				Questo=Questo.next;

		if(pos=='s')
			if(Questo.prev!=null)
				Questo=Questo.prev;

		
		return Questo.info;
	}
}
