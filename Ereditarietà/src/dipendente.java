public class dipendente extends persona
{
	private int id;
	private float stipendio;
	private int annoDiAssunzione;
	
	public dipendente()
	{
		super();
		id=annoDiAssunzione=0;
		stipendio=0;
	}
	
	public dipendente(String nome, int id, float stipendio, int annoDiAssunzione)
	{
		super(nome);
		this.id=id;
		this.annoDiAssunzione=annoDiAssunzione;
		this.stipendio=stipendio;
	}
	
	public void setId(int id)
	{
		this.id=id;
	}
	
	public void setStipendio(float stipendio)
	{
		this.stipendio=stipendio;
	}
	
	public void setAnnoDiAssunzione(int annoDiAssunzione)
	{
		this.annoDiAssunzione=annoDiAssunzione;
	}
	
	public int getId()
	{
		return id;
	}
	
	public float getStipendio()
	{
		return stipendio;
	}
	
	public int getAnnoDiAssunzione()
	{
		return annoDiAssunzione;
	}
	
	public boolean equals(dipendente d)
	{
		return super.equals(d) && this.id==d.id && this.stipendio==stipendio && this.annoDiAssunzione==d.annoDiAssunzione;
	}
	
	public String toString()
	{
		return super.toString()+"\n"+id+" "+stipendio+" "+annoDiAssunzione;
	}

	public void scriviOutpu()
	{
		super.scriviOutput();
		System.out.println("Id: "+id+"\nStipendio: "+stipendio+"\nAnno di assunzione: "+annoDiAssunzione);
	}
}
