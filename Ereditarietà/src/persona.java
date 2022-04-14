public class persona 
{
	private String nome;
	
	public persona()
	{
		nome="";
	}
	
	public persona(String nome)
	{
		this.nome=nome;
	}
	
	public void setNome(String nome)
	{
		this.nome=nome;
	}
	
	public String getNome()
	{
		return nome;
	}
	
	public void scriviOutput()
	{
		System.out.println("Nome: " + nome);
	}
	
	public boolean hannoLoStessoNome(persona p1)
	{
		return this.nome.equalsIgnoreCase(p1.nome);
	}
	
	public String toString()
	{
		return nome;
	}
	
	public boolean equals(persona p)
	{
		return this.nome.equalsIgnoreCase(p.nome);
	}
}