import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class CodiceFiscale 
{
    private String nome, cognome, mese, comune, codiceComune;
    private int anno, giorno;
    private char sesso;

    //costruttore
    public CodiceFiscale()
    {
       anno=giorno=0;
       sesso='a';
       nome=cognome=mese=comune="";
    }

    //costruttore
    public CodiceFiscale(String newCognome, String newNome, char newSesso, int newAnno, String newMese, int newGiorno, String newComune)
    {
       cognome=newCognome;
       nome=newNome;
       sesso=newSesso;
       anno=newAnno;
       mese=newMese;
       giorno=newGiorno;
       comune=newComune;
    }

    public void setCognome(String newCognome)
    {
        cognome=newCognome;
    }

    public void setNome(String newNome)
    {
        nome=newNome;
    }

    public void setSesso(char newSesso)
    {
        newSesso=Character.toUpperCase(newSesso);

        if(newSesso=='M' || newSesso=='F')
            sesso=newSesso;
        else
        {
            System.out.print("ERROR: wrong sex entered");
            System.exit(0);
        }
    }

    public void setAnno(int newAnno)
    {
        if(newAnno>0)
            anno=newAnno;
        else
        {
            System.out.print("ERROR: negative year entered");
            System.exit(0);
        }
    }

    public void setMese(String newMese)
    {
        mese=newMese;
    }

    public void setGiorno(int newGiorno)
    {
        if(newGiorno>0)
            giorno=newGiorno;
        else
        {
            System.out.print("ERROR: negative day entered");
            System.exit(0);
        }
    }

    public void setComune(String newComune)
    {
        comune=newComune;
    }

	public void setCodiceComune(String codiceComune) 
	{
		this.codiceComune=codiceComune;
	}

    public String getCognome()
    {
        return cognome;
    }

    public String getNome()
    {
        return nome;
    }

    public char getSesso()
    {
        return sesso;
    }

    public int getAnno()
    {
        return anno;
    }

    public String getMese()
    {
        return mese;
    }

    public int getGiorno()
    {
        return giorno;
    }

    public String getComune()
    {
        return comune;
    }

	public String getCodiceComune() 
	{
		return codiceComune;
	}

    public String generaCodiceFiscale()
	{
		String codiceFiscale="";

		codiceFiscale+=codCogn(cognome);	
		codiceFiscale+=codNome(nome);

		if(anno%100==0)
			codiceFiscale+="0";
		if(anno%100<10)
			codiceFiscale+="0";

		codiceFiscale+=String.valueOf(anno%100);
		codiceFiscale+=codMese(mese);
		
		if(sesso=='F')
			giorno+=40;

		if(giorno<10)
			codiceFiscale+="0";

		codiceFiscale+=String.valueOf(giorno);

		if(codiceComune=="")
			codiceFiscale+=codComune(comune);
		else
			codiceFiscale+=codiceComune;

		codiceFiscale+=checkChar(codiceFiscale);
		
		return codiceFiscale;
	}

    public static String codComune(String comune)
	{
		comune=comune.toLowerCase();
		String nomeFile="comuni.txt";
		Scanner fin=null;
		try
		{
			fin=new Scanner(new File(nomeFile));
		}
		catch(FileNotFoundException e)
		{
			System.out.print("Errore nell'aprire " + nomeFile);
			System.exit(0);
		}
		
		String com="", codice="";
		while(fin.hasNextLine())
		{
			com=fin.nextLine();

			if(comune.equals(com.toLowerCase().substring(0, com.length()-5)))
				codice=com.substring(com.length()-4, com.length());
		}

		fin.close();
		return codice;
	}

    public static String codNome(String nome)
	{
		nome=nome.replaceAll(" ", "");
		nome=nome.toUpperCase();
		String s="";
		int cont=0;

		for(int i=0; i<nome.length(); i++)
			if((nome.charAt(i)!='A' && nome.charAt(i)!='E' && nome.charAt(i)!='I' && nome.charAt(i)!='O' && nome.charAt(i)!='U'))
				cont++;

		if(cont==3)
			s=codCogn(nome);
		else
		{		
			cont=1;
			for(int i=0; i<nome.length() && s.length()<3; i++)
				if((nome.charAt(i)!='A' && nome.charAt(i)!='E' && nome.charAt(i)!='I' && nome.charAt(i)!='O' && nome.charAt(i)!='U'))
				{
					if(cont!=2)
						s+=nome.charAt(i);
					cont++;
				}
			
			for(int i=0; i<nome.length() && s.length()<3; i++)
				if((nome.charAt(i)=='A' || nome.charAt(i)=='E' || nome.charAt(i)=='I' || nome.charAt(i)=='O' || nome.charAt(i)=='U'))
					s+=nome.charAt(i);
			
			while(s.length()<3)
				s+='X';
		}
		return s; 
	}
	
	public static String codCogn(String cognome)
	{
		cognome=cognome.toUpperCase();
		cognome=cognome.replaceAll(" ", "");
		String s="";
		
		for(int i=0; i<cognome.length() && s.length()<3; i++)
			if((cognome.charAt(i)!='A' && cognome.charAt(i)!='E' && cognome.charAt(i)!='I' && cognome.charAt(i)!='O' && cognome.charAt(i)!='U'))
				s+=cognome.charAt(i);
		
		for(int i=0; i<cognome.length() && s.length()<3; i++)
			if((cognome.charAt(i)=='A' || cognome.charAt(i)=='E' || cognome.charAt(i)=='I' || cognome.charAt(i)=='O' || cognome.charAt(i)=='U'))
				s+=cognome.charAt(i);
		
		while(s.length()<3)
			s+='X';

		return s; 
	}
	
	public static char codMese(String mese)
	{
		mese=mese.toLowerCase();
		char opz='A';
		
		switch(mese)
		{
		case "gennaio": opz='A'; break;
		case "febbraio": opz='B'; break;
		case "marzo": opz='C'; break;
		case "aprile": opz='D'; break;
		case "maggio": opz='E'; break;
		case "giugno": opz='H'; break;
		case "luglio": opz='L'; break;
		case "agosto": opz='M'; break;
		case "settembre": opz='P'; break;
		case "ottobre": opz='R'; break;
		case "novembre": opz='S'; break;
		case "dicembre": opz='T'; break;
		}
		
		return opz;
	}
	
	public static char checkChar(String cF)
	{
		int cont=0;
		
		for(int i=0; i<cF.length(); i++)
		{
			if(i%2==1)
				if(Character.isDigit(cF.charAt(i)))
					cont+=cF.charAt(i)-'0';
				else
					cont+=cF.charAt(i)-'A';
					
			else
				switch(cF.charAt(i))
				{
					case '0': cont+=1; break;
					case '1': cont+=0; break;
					case '2': cont+=5; break;
					case '3': cont+=7; break;
					case '4': cont+=9; break;
					case '5': cont+=13; break;
					case '6': cont+=15; break;
					case '7': cont+=17; break;
					case '8': cont+=19; break;
					case '9': cont+=21; break;
					case 'A': cont+=1; break;
					case 'B': cont+=0; break;
					case 'C': cont+=5; break;
					case 'D': cont+=7; break;
					case 'E': cont+=9; break;
					case 'F': cont+=13; break;
					case 'G': cont+=15; break;
					case 'H': cont+=17; break;
					case 'I': cont+=19; break;
					case 'J': cont+=21; break;
					case 'K': cont+=2; break;
					case 'L': cont+=4; break;
					case 'M': cont+=18; break;
					case 'N': cont+=20; break;
					case 'O': cont+=11; break;
					case 'P': cont+=3; break;
					case 'Q': cont+=6; break;
					case 'R': cont+=8; break;
					case 'S': cont+=12; break;
					case 'T': cont+=14; break;
					case 'U': cont+=16; break;
					case 'V': cont+=10; break;
					case 'W': cont+=22; break;
					case 'X': cont+=25; break;
					case 'Y': cont+=24; break;
					case 'Z': cont+=23; break;
				}
		}
		return (char)('A'+(cont%26));
		
	}
}