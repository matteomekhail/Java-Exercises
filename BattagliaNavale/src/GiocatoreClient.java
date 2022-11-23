import java.util.Scanner;

public class GiocatoreClient 
{
	public static void main(String[] args) 
	{
		// dichiarazione variabili
		Scanner scanner=new Scanner(System.in);
		Client client=new Client();
		Field field;
		int[] barche={2, 1};
		int porta, x, y;
		String ip, msg="";
		boolean isWin=true, isHit=false;
		
		// connessione con il server
		System.out.println("Connessione con il server");
		System.out.print("Inserisci l'indirizzo del server: ");
		ip=scanner.nextLine();
		System.out.print("Inserisci la porta del server: ");
		porta=scanner.nextInt();
		client.connection(ip, porta);
		scanner.nextLine();

		while(true)
		{
			menu();
			switch(scanner.nextLine().charAt(0)) 
			{
				case '1':
				{
					regole();
					System.out.println("Premi un tasto per tornare al menù..");
					scanner.nextLine();
					break;
				}
				case '2':
					do
					{
						field=new Field();
						System.out.print("\033[H\033[2J");

						// inserimento barche
						for(int i=0; i<barche.length; i++)
							for(int j=0; j<barche[barche.length-i-1]; j++)
								field.inserisciBarca(barche[i]);

						System.out.println("Questa è la tua mappa \n");
						field.printMyMap();

						// clear buffer
						System.out.println("Premi un tasto per continuare");
						scanner.nextLine();
						System.out.print("\033[H\033[2J");

						// gioco
						do 
						{
							field.printMap();

							// mio turno
							System.out.println("\033[H\033[2J"+"Tuo turno\n");
							field.printMap();
							do
							{
								System.out.println("Colpisci il nemico");
								System.out.print("Posizione x (A/J): ");
								x=insertValue('A', 'J');

								System.out.print("Posizione y (0/9): ");
								y=insertValue('0', '9');

								msg=x+":"+y;
								client.sendMessageToServer(msg);
								msg=client.reciveMessage();

								isHit=msg.charAt(0)=='1'?true:false;
								isWin=msg.charAt(4)=='1'?true:false;

								field.hitEnemyBoat(x, y, isHit);

								System.out.println("\033[H\033[2J"+"Tuo turno\n");

								System.out.print((char)(x+'A')+":"+y+"->");
								if(isHit)
									if(msg.charAt(2)=='1')
										System.out.println("AFFONDATO\n");
									else
										System.out.println("COLPITO\n");

								field.printMap();

							}while(isHit && !isWin);

							if(isWin)
								break;

							// turno avversario
							System.out.println("\033[H\033[2J"+"Turno avversario\n");
							field.printMap();
							do 
							{
								msg=client.reciveMessage();
								x=msg.charAt(0)-'0';
								y=msg.charAt(2)-'0';

								isHit=field.isHit(x, y);
								isWin=field.win();
								msg=isHit?"1:":"0:";
								msg+=field.isDestroyed(x, y)?"1:":"0:";
								msg+=isWin?"1":"0";
								client.sendMessageToServer(msg);
								System.out.println("\033[H\033[2J"+"Turno avversario\n");
								field.printMap();

							}while(isHit && !isWin);
						}while(!isWin);

						if(isWin && !field.win())
							System.out.println("Hai vinto!");
						else
							System.out.println("Mi dispiace hai perso");
							
						System.out.println("Vuoi continuare a giocare? (y/n)");
						if(scanner.nextLine().charAt(0)!='y') break;

					}while(true);
				case '3':
				{
					scanner.close();
					System.exit(0);
				}
			}
		}
	}

	public static int insertValue(Character l, Character r)
	{
		String input;
		Scanner scanner=new Scanner(System.in);
		int val;

		do
		{
			input=scanner.nextLine();
			if(input.length()==1 && Character.toUpperCase(input.charAt(0))>=l && Character.toUpperCase(input.charAt(0))<=r)
			{
				val=Character.toUpperCase(input.charAt(0))-l;
				break;
			}
			else
				System.out.println("Input non valido");

		}while(true);
		
		scanner.close();

		return val;
	}

	private static void menu()
	{
		System.out.print("\033[H\033[2J");
		System.out.println("Benvenuti nel gioco Battaglia Navale\n");
		System.out.println("1) Regole");
		System.out.println("2) Gioco");
		System.out.println("3) Esci");
	}

	private static void regole()
	{
		System.out.print("\033[H\033[2J");
		System.out.println("REGOLE");
		System.out.println("Ogni nave deve essere posizionata orizzontalmente o verticalmente, non in diagonale, attraverso spazi di griglia.");
		System.out.println("Le navi NON possono toccarsi e NON possono essere nello stesso spazio.");
		System.out.println("Non è possibile modificare la posizione delle navi dopo l’inizio del gioco.");
		System.out.println("Ogni volta che si colpisce la nave si può riattaccare fino a quando non si sbaglia o vince");
		System.out.println("\nOgni giocatore ha a disposizione 10 imbarcazioni, suddivise in:");
		System.out.println("N.1 Barca da 4 caselle");
		System.out.println("N.2 Barche da 3 caselle");
		System.out.println("N.3 Barche da 2 caselle");
		System.out.println("N.4 Barche da 1 casella");
		System.out.println("\nLegenda:");
		System.out.println("\u25A0: Barca");
		System.out.println("X: Colpito");
		System.out.println("\u00a7: Nulla");
		System.out.println("BUON DIVERTIMENTO");
	}
}