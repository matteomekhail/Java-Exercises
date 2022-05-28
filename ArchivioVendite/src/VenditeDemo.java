public class VenditeDemo 
{
	public static void main(String[] args) 
	{
		Vendita semplice=new Vendita("tappetino auto", 10.00);
		VenditaScontata scontato=new VenditaScontata("tappetino auto", 11.00, 10);

		System.out.println(semplice.toString());
		System.out.println(scontato.toString());

		if(scontato.minoreDi(semplice))
			System.out.println("Il prodotto scontato costa meno");
		else
			System.out.println("Il prodotto scontato non costa meno");

		Vendita prezzoNormale=new Vendita("portabicchieri", 9.90);
		VenditaScontata prezzoSpec=new VenditaScontata("portabicchieri", 11.0, 10);

		System.out.println(prezzoNormale.toString());
		System.out.println(prezzoSpec.toString());

		if(prezzoSpec.uguaglianzaVendite(prezzoNormale))
			System.out.println("Il costo totale è lo stesso");
		else
			System.out.println("Il costo totale è diverso");

		System.out.println(prezzoSpec.totale());
	}    
}