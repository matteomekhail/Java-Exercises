public class medico extends personale
{
	private String laurea;
	
	public medico(String laurea, String cognome, int matricola)
	{
		super(cognome, matricola);
		this.laurea=laurea;
	}
	
	public boolean equals(medico m)
	{
		return super.equals(m) && this.laurea==m.laurea;
	}
	
	public medico(medico m)
	{
		super(m);
		this.laurea=m.laurea;
	}
	
	public String toString()
	{
		return super.toString()+" "+laurea;
	}
	
	public void setLaurea(String laurea)
	{
		this.laurea=laurea;
	}
	
	public String getLaurea()
	{
		return laurea;
	}
	
	public void visualizza()
	{
		System.out.print("laurea in: "+laurea);
	}
}