public class nonLaureato extends studente
{
	private int annoDiCorso;
	
	public nonLaureato()
	{
		super();
		annoDiCorso=0;
	}
	
	public nonLaureato(String nome, int matricola, int annoDiCorso)
	{
		super(nome, matricola);
		this.annoDiCorso=annoDiCorso;
	}
	
	public void setAnnoDiCorso(int annoDiCorso)
	{
		this.annoDiCorso=annoDiCorso;
	}
	
	public int getAnnoDiCorso()
	{
		return annoDiCorso;
	}
	
	public void scriviOutput()
	{
		super.scriviOutpu();
		System.out.println("anno di corso: " + annoDiCorso);
	}
	
	public String toString()
	{
		return super.toString()+"\n"+annoDiCorso;
	}
	
	public boolean equals(nonLaureato nL)
	{
		return this.equals(nL) && this.annoDiCorso==nL.annoDiCorso;
	}
}