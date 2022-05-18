public class cifrarioCesare implements CodificaMessaggio 
{
	private String testo;
	
	cifrarioCesare(String testo)
	{
		this.testo=testo;
	}

	public String codifica(int shift)
	{
		String testoCifrato="";
		
		for(int i=0; i<testo.length(); i++)
			testoCifrato+=(char)('a'+((testo.charAt(i)-'a'+shift)%26));
		
		return testoCifrato;
	}

	@Override
	public String codifica() {

		return null;
	}

}