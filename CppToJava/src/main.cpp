//MASTERMIND
//Copiright 2021 Testa-Zicari-Contiero
#include <iostream>
#include <algorithm>
#include <math.h>
#include <stdlib.h>
#include <time.h>
#include <conio.h>
#include <windows.h>
using namespace std;

const int N=4; //dimensione chiave
const int BASE=6;
const int Tent=10; //tentetivi
const int Riga=360; //numero permutazioni 

string controllo(int [N], int [N]); //risposta
void genera(int [][N]);	//generazione delle combinazioni
void inputTent(int, int, int [N]); //input con verifica ripetizioni
void titolo(); //si spiega da solo
void legenda(); //si spiega da solo
void regole(); //si spiega da solo
string inputRisp(); //risposta versione 2 
int pcHack(int [][N], int, string, int); //indovinatore

int main() 
{
	srand(time(0));
	int player[N];
	int nRow, cTent, diffRighe;
	int seq[Riga][N];
	bool ver[Riga]={false};
	bool win;
	char opz;
	string risposta="";
	titolo();
	
	while(1)
	{	
		system("cls");		//men�
		cout<<string(53, ' ')<<char(201)<<string(12, char(205))<<char(187)<<endl;
		cout<<string(53, ' ')<<char(186)<<"    MEN"<<char(233)<<"    "<<char(186)<<endl;
		cout<<string(53, ' ')<<char(200)<<string(12, char(205))<<char(188)<<endl<<endl;
		cout<<string(14, ' ')<<"1. NUOVA PARTITA"<<string(25, ' ')<<"2. REGOLE"<<string(29, ' ')<<"3. ESCI"<<endl;
		cout<<endl;
		do
		{
			opz=getch();
		}while(!isdigit(opz) || opz>'3');
		
		system("cls");
		switch(opz)
		{
			case '1':	//nuova partita
			{   
				genera(seq);  
				       
				system("cls");
				cout<<string(52, ' ')<<char(201)<<string(15, char(205))<<char(187)<<endl;
				cout<<string(52, ' ')<<char(186)<<" NUOVA PARTITA "<<char(186)<<endl;
				cout<<string(52, ' ')<<char(200)<<string(15, char(205))<<char(188)<<endl<<endl;
				cout<<string(30, ' ')<<"1. UOMO vs COMPUTER"<<string(22, ' ')<<"2. COMPUTER vs UOMO"<<endl;
				do
					opz=getch();
				while(!isdigit(opz) || opz>'2');
				
				switch(opz)
				{
					case '1':	//HvPC
					{
						win=false;
						int shift=0;
						cTent=0;
						system("cls");
						cout<<string(51, ' ')<<char(201)<<string(18, char(205))<<char(187)<<endl;
						cout<<string(51, ' ')<<char(186)<<" UOMO vs COMPUTER "<<char(186)<<endl;
						cout<<string(51, ' ')<<char(200)<<string(18, char(205))<<char(188)<<endl<<endl;
						legenda();
						
						nRow=rand()%Riga;
						cout<<string(34, ' ')<<char(201)<<string(50, char(205))<<char(187)<<endl;
						cout<<string(36, ' ')<<"N TENTATIVO"<<string(10, ' ')<<"TENTATIVO"<<string(10, ' ')<<"RISPOSTA"<<endl;
						
						while(cTent<Tent && win==false)
						{
							if(cTent+1==pow(10,shift))	//diminuisce gli spazi quando c'� la doppia cifra
								shift++;
							cout<<string(36, ' ')<<cTent+1<<string(21-shift, ' ');	
							inputTent(1, BASE, player);
							risposta=controllo(seq[nRow], player);
							cout<<string(15, ' ')<<risposta<<endl;
								
							if(risposta=="XXXX")
								win=true;
							else
								cTent++;
						}		
						
						if(win)
						{
							cout<<string(47, ' ')<<char(201)<<string(24, char(205))<<char(187)<<endl;
							cout<<string(47, ' ')<<char(186)<<"    Bravo, hai vinto    "<<char(186)<<endl;
							cout<<string(47, ' ')<<char(200)<<string(24, char(205))<<char(188)<<endl;
						}
						else
						{
							cout<<string(47, ' ')<<char(201)<<string(24, char(205))<<char(187)<<endl;
							cout<<string(47, ' ')<<char(186)<<" Mi dispiace, hai perso "<<char(186)<<endl;
							cout<<string(47, ' ')<<char(200)<<string(24, char(205))<<char(188)<<endl;
							cout<<string(44, ' ')<<char(201)<<string(31, char(205))<<char(187)<<endl;
							cout<<string(44, ' ')<<char(186)<<"   Il numero giusto era ";
							for(int i=0; i<N; i++)
								cout<<seq[nRow][i];
							cout<<string(3, ' ')<<char(186)<<endl;
							cout<<string(44, ' ')<<char(186)<<" Riprova, sarai piu' fortunato "<<char(186)<<endl;
							cout<<string(44, ' ')<<char(200)<<string(31, char(205))<<char(188)<<endl<<endl;	
						}
							
						cout<<endl;
						system("pause");
						break;
					}
					case '2':	//PCvH
					{
						cTent=0;
						win=false;
						int lastRiga=Riga, shift=0;
						system("cls");
						cout<<string(51, ' ')<<char(201)<<string(18, char(205))<<char(187)<<endl;
						cout<<string(51, ' ')<<char(186)<<" COMPUTER vs UOMO "<<char(186)<<endl;
						cout<<string(51, ' ')<<char(200)<<string(18, char(205))<<char(188)<<endl<<endl;
						
						nRow=rand()%lastRiga;
						cout<<string(34, ' ')<<char(201)<<string(50, char(205))<<char(187)<<endl;
						cout<<string(36, ' ')<<"N TENTATIVO"<<string(10, ' ')<<"TENTATIVO"<<string(10, ' ')<<"RISPOSTA"<<endl;	
						
						while(cTent<Tent && win==false)
						{
							if(cTent+1==pow(10,shift))	//diminuisce gli spazi quando c'� la doppia cifra
								shift++;
							cout<<string(36, ' ')<<cTent+1<<string(21-shift, ' ');
							for(int i=0; i<N; i++)
								cout<<seq[nRow][i];
							
							cout<<string(15, ' ');	
							risposta=inputRisp();
							cout<<endl;	
							
							if(risposta=="XXXX")
								win=true;
							else
							{	
								lastRiga=pcHack(seq, lastRiga, risposta, nRow);
									
								if(lastRiga>1)	//verifica il numero di righe utili
									nRow=rand()%lastRiga;
								else
									nRow=0;	
									
								cTent++;
							}
						}
						
						if(win)
						{
							cout<<endl<<string(49, ' ')<<char(201)<<string(22, char(205))<<char(187)<<endl;
							cout<<string(49, ' ')<<char(186)<<" Il computer ha vinto "<<char(186)<<endl;
							cout<<string(49, ' ')<<char(200)<<string(22, char(205))<<char(188)<<endl;	
						}
						else
						{
							cout<<endl<<string(49, ' ')<<char(201)<<string(22, char(205))<<char(187)<<endl;
							cout<<string(49, ' ')<<char(186)<<" Il computer ha perso "<<char(186)<<endl;
							cout<<string(49, ' ')<<char(200)<<string(22, char(205))<<char(188)<<endl;
						}
						system("pause");
						break;
					}
				}	    
				break;
			}
			case '2':	//regole
			{
				system("cls");
				cout<<string(54, ' ')<<char(201)<<string(10, char(205))<<char(187)<<endl;
				cout<<string(54, ' ')<<char(186)<<"  REGOLE  "<<char(186)<<endl;
				cout<<string(54, ' ')<<char(200)<<string(10, char(205))<<char(188)<<endl<<endl;
				
				regole();
				break;
			}	
			case '3':
			{
				system("cls");
				cout<<string(12, '\n')<<string(44, ' ')<<char(201)<<string(32, char(205))<<char(187)<<endl;
				cout<<string(44, ' ')<<char(186)<<" Grazie per aver giocato con me "<<char(186)<<endl;
				cout<<string(44, ' ')<<char(200)<<string(32, char(205))<<char(188)<<string(12, '\n');
				return 0;	
			}	
		}	
	}

}

void genera(int M[][N])	
{
	unsigned short riga=0, c1=0, c2=1, c3=2, c4=3;
	
	do
	{
		if(c1!=c2 && c1!=c3 && c1!=c4 && c2!=c3 && c2!=c4 &&c3!=c4)
		{
			M[riga][0]=c1+1;
			M[riga][1]=c2+1;
			M[riga][2]=c3+1;
			M[riga][3]=c4+1;
			riga++;
		}

		c4++;
		if(c4==BASE)
		{
			c4=0;
			c3++;
			if(c3==BASE)
			{
				c2++;
				c3=0;
				if(c2==BASE)
				{
					c2=0;
					c1++;
				}	
			}
		}
	}while(c1<BASE);
}

string controllo(int key[N], int player[N])
{
	string risp="";
	for(int i=0; i<N; i++)
		for(int j=0; j<N; j++)
			if(key[i]==player[j])
				if(i==j)
					risp.push_back('X');
				else
					risp.push_back('O');
	
	sort(risp.begin(), risp.end());
	reverse(risp.begin(), risp.end());
	
	return risp;
}

void inputTent(int min, int max, int player[N])
{
	char x;
	int valore, j=0;
	
	for(int i=0; i<N; i++)
		player[i]=0;
	
	do
	{
		x=getch();
		valore=x-'0';
		
		if(isdigit(x) && valore>=min && valore<=max)
		{
			if(player[0]!=valore && player[1]!=valore && player[2]!=valore && player[3]!=valore)
			{
				player[j++]=valore;
				cout<<x;
			}	
			else
			{
				player[j]=0;
				Beep(1000, 250);
			}
		}
		else
			Beep(1000, 250);
		
	}while(j<N);
}

void titolo()
{
	cout<<string(12, '\n')<<string(55, ' ')<<"LOADING..."<<endl<<string(55, ' ');
    for(int i=0; i<3; i++)
    {
		cout<<string(3, char(219));
		Sleep(500);
	}	
	system("cls");
	cout<<string(12, '\n')<<string(53, ' ')<<char(201)<<string(13, char(205))<<char(187)<<endl;
	cout<<string(53, ' ')<<char(186)<<" Master Mind "<<char(186)<<endl;
	cout<<string(53, ' ')<<char(200)<<string(13, char(205))<<char(188);
	cout<<string(15, '\n')<<char(184)<<"Testa-Zicari-Contiero 2021";
	Sleep(2000);
}

void legenda()
{
	cout<<string(42, ' ')<<char(201)<<char(205)<<"LEGENDA"<<string(29, char(205))<<char(187)<<endl;
	cout<<string(42, ' ')<<char(186)<<" X: numero giusto al posto giusto"<<string(4, ' ')<<char(186)<<endl;
	cout<<string(42, ' ')<<char(204)<<string(37, char(205))<<char(185)<<endl;
	cout<<string(42, ' ')<<char(186)<<" O: numero giusto al posto sbagliato"<<string(1, ' ')<<char(186)<<endl;
	cout<<string(42, ' ')<<char(200)<<string(37, char(205))<<char(188)<<endl<<endl;
}

void regole()
{
	cout<<string(1, ' ')<<char(201)<<string(57, char(205))<<char(203)<<string(58, char(205))<<char(187)<<endl;
	cout<<string(1, ' ')<<char(186)<<string(20, ' ')<<"UMANO VS COMPUTER"<<string(20, ' ')<<char(186)<<string(20, ' ')<<"COMPUTER VS UMANO"<<string(21, ' ')<<char(186)<<endl;
	cout<<string(1, ' ')<<char(204)<<string(57, char(205))<<char(206)<<string(58, char(205))<<char(185)<<endl;
	cout<<string(1, ' ')<<char(186)<<"In questa modalita la macchina sceglie una combinazione  "<<char(186)<<string(1, ' ')<<"In questa modalita sarai tu a scegliere una combinazione "<<char(186)<<endl;
	cout<<string(1, ' ')<<char(186)<<"di 4 numeri compresi tra 1 e 6; il tuo compito e' quello "<<char(186)<<string(1, ' ')<<"e il programma avra' il compito di indovinarla.          "<<char(186)<<endl;
	cout<<string(1, ' ')<<char(186)<<"di scoprire questa combinazione. Il programma ti         "<<char(186)<<string(1, ' ')<<"Proprio come te il programma avra' "<<Tent<<" tentativi.         "<<char(186)<<endl;
	cout<<string(1, ' ')<<char(186)<<"restituira' 2 diversi simboli ad ogni tentativo:         "<<char(186)<<string(1, ' ')<<"Tutto quello che dovrai fare sara' pensare ad una        "<<char(186)<<endl;
	cout<<string(1, ' ')<<char(186)<<"1) X: hai indovinato l'esatta posizione di un numero     "<<char(186)<<string(1, ' ')<<"combinazione e scrivere le X e le O della risposta.      "<<char(186)<<endl;
	cout<<string(1, ' ')<<char(186)<<"2) O: un numero e' presente nella posizione sbaglaita    "<<char(186)<<string(1, ' ')<<"Ovviamente devi sperare di non perdere.                  "<<char(186)<<endl;
	cout<<string(1, ' ')<<char(186)<<"Appena avviata la partita il programma ti fornira' un'   "<<char(186)<<string(58, ' ')<<char(186)<<endl;
	cout<<string(1, ' ')<<char(186)<<"apposita legenda.                                        "<<char(186)<<string(58, ' ')<<char(186)<<endl;
	cout<<string(1, ' ')<<char(186)<<"Per vincere avrai a disposizione "<<Tent<<" tentativi.           "<<char(186)<<string(58, ' ')<<char(186)<<endl;
	cout<<string(1, ' ')<<char(186)<<"Buona fortuna "<<char(2)<<"                                          "<<char(186)<<string(58, ' ')<<char(186)<<endl;
	cout<<string(1, ' ')<<char(200)<<string(57, char(205))<<char(202)<<string(58, char(205))<<char(188)<<endl;			
	cout<<endl<<string(31, ' ')<<char(144)<<" tutto chiaro? ";
	system("pause");
}

string inputRisp()
{
	char x;
	int j=0;
	string risp="";
	
	do
	{
		x=getch();
		if(x!=13)
		{
			if(x=='X' || x=='O')
			{
				risp.push_back(x);
				j++;
				cout<<x;
			}	
			else
				Beep(1000, 250);
		}
		else
			break;	
	}while(j<N);
	
	sort(risp.begin(), risp.end());	//nel caso l'utente non metta in ordine
	reverse(risp.begin(), risp.end());
	
	return risp;
}

int pcHack(int seq[][N], int righe, string s, int nRow)
{
	int cont=0;
	int scelta[N];
	
	for(int i=0; i<N; i++)
		scelta[i]=seq[nRow][i];
		
	for(int i=0; i<righe; i++)
	{
		if(i!=nRow)
			if(s==controllo(scelta, seq[i]))
			{
				for(int j=0; j<N; j++)
					seq[cont][j]=seq[i][j];

				cont++;	
			}
	}
	return cont;
}
