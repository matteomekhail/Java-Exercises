public class specializzando extends medico
{
	private String specializzazione;
	
	public specializzando(String laurea, String cognome, int matricola, String specializzazione)
	{
		super(laurea, cognome, matricola);
		this.specializzazione=specializzazione;
	}
	
	public specializzando(specializzando s)
	{
		super(s);
		this.specializzazione=s.specializzazione;
	}
	
	public void visualizza()
	{
		System.out.println("Specializzazione: "+specializzazione);
	}
}