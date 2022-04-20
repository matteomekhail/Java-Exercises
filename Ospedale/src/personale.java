public class personale 
{
	private String cognome;
	private int matricola;
	
	public personale(String cognome, int matricola)
	{
		this.cognome=cognome;
		this.matricola=matricola;
	}
	
	public personale(personale p)
	{
		this.cognome=p.cognome;
		this.matricola=p.matricola;
	}
	
	public boolean equals(personale p)
	{
		return this.matricola==p.matricola && this.cognome.equalsIgnoreCase(p.cognome);
	}
	
	public String toString()
	{
		return cognome+" "+matricola;
	}
	
	public String getCognome()
	{
		return cognome;
	}
	
	public int getMatricola()
	{
		return matricola;
	}
	
	public void setCogome(String cognome)
	{
		this.cognome=cognome;
	}
	
	public void setMatricola(int matricola)
	{
		this.matricola=matricola;
	}
	
	public void visualizza(){}
}
