public class docente extends dipendente
{
    private String corso;
    private int annualita;
    private String dipartimento;

    public docente()
    {
        super();
        corso=dipartimento="";
        annualita=0;
    }

    public docente(String nome, int id, float stipendio, int annoDiAssunzione, String corso, int annualita, String dipartimento)
    {
        super(nome, id, stipendio, annoDiAssunzione);
        this.annualita=annualita;
        this.corso=corso;
        this.dipartimento=dipartimento;
    }

    public int getAnnualita()
    {
        return annualita;
    }

    public String getCorso()
    {
        return corso;
    }

    public String getDipartimeno()
    {
        return dipartimento;
    }

    public void setAnnualita(int annualita)
    {
        this.annualita=annualita;
    }

    public void setCorso(String corso)
    {
        this.corso=corso;
    }

    public void setDipartimeno(String dipartimento)
    {
        this.dipartimento=dipartimento;
    }

    public boolean equals(docente d)
    {
        return this.equals(d) && this.corso.equalsIgnoreCase(d.corso) && this.annualita==d.annualita && this.dipartimento.equalsIgnoreCase(d.dipartimento);
    }

    public void scriviOutput()
    {
        super.scriviOutput();
        System.out.println("Corso: " + corso + "\nAnnualità: " + annualita + "\nDipartimento: " + dipartimento);
    }

    public String toString()
    {
        return super.toString()+"\n"+corso+" "+annualita+" "+dipartimento;
    }
}
