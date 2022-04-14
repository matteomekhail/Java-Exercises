public class studente extends persona
{
	private int matricola;
	
	public studente()
	{
		super();
		matricola=0;
	}
	
	public studente(String nome, int matricola)
	{
		super(nome);
		this.matricola=matricola;
	}
	
	public void reimposta(String nome, int matricola)
	{
		setNome(nome);
		this.matricola=matricola;
	}
	
	public int getMatricola()
	{
		return matricola;
	}
	
	public void setMatricola(int matricola)
	{
		this.matricola=matricola;
	}
	
	public void scriviOutpu()
	{
		super.scriviOutput();
		System.out.println("Matricola: " + matricola);
	}
	
	public boolean equals(studente Stud)
	{
		return this.equals(Stud) && this.matricola==Stud.matricola;
	}
	
	public String toString()
	{
		return super.toString()+"\n"+matricola;
	}
}