public class cifrarioCombinazione implements CodificaMessaggio 
{
	private String testo;
	
	cifrarioCombinazione(String testo)
	{
		this.testo=testo;
	}

	public String codifica()
	{
		String testoCifrato="";
        String t1="", t2="";
        int meta=testo.length()/2;

        if(testo.length()%2!=0)
            meta++;

        t1=testo.substring(0, meta);
        t2=testo.substring(meta, testo.length());
		
		for(int i=0; i<t2.length(); i++)
			testoCifrato+=t1.charAt(i)+t2.charAt(i);

		if(testoCifrato.length()!=testo.length())
			testoCifrato+=t1.charAt(t1.length());
        
		return testoCifrato;
	}

}