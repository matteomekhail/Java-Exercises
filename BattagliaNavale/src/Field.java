import java.util.Scanner;

public class Field 
{
	private final int MAXDimension=10;
	private char[][] map;
	private char[][] enemyMap;
	private Ship[] boats;
	private int index;

	public Field() 
	{
		this.map=new char[MAXDimension][MAXDimension];
		this.enemyMap=new char[MAXDimension][MAXDimension];
		this.boats=new Ship[10];
		this.index=0;

		for(int i=0; i<MAXDimension; i++)
			for(int j=0; j<MAXDimension; j++)
				map[i][j]=enemyMap[i][j]='-';
	}

	private boolean isAviablePosition(int x, int y, int dim, boolean verticale)
	{
		x=Math.abs(x);
		y=Math.abs(y);

		if(x>10 || y>10)
			return false;

		int i;
		if(verticale)
		{
			if(y+dim>MAXDimension) 
				y-=(y+dim)%MAXDimension;

			//posizione della nave
			for(i=0; i<dim; i++)
				if(map[y+i][x]!='-') return false;

			if(y>=0 && y+dim-1<9)
			{
				if(map[y+dim][x]!='-') return false;
				if(x>=0 && x<9 && map[y+dim][x+1]!='-') return false;
				if(x>0 && x<=9 && map[y+dim][x-1]!='-') return false;
			}

			if(y>0 && y+dim-1<=9)
			{
				if(map[y-1][x]!='-') return false;
				if(x>=0 && x<9 && map[y-1][x+1]!='-') return false;
				if(x>0 && x<=9 && map[y-1][x-1]!='-') return false;
			}

			if(x>=0 && x<9)
				for(i=0; i<dim; i++)
					if(map[y+i][x+1]!='-') return false;

			if(x>0 && x<=9)
				for(i=0; i<dim; i++)
					if(map[y+i][x-1]!='-') return false;
		}
		else
		{
			if(x+dim>MAXDimension) 
				x-=(x+dim)%MAXDimension;

			//posizione della nave
			for(i=0; i<dim; i++)
				if(map[y][x+i]!='-') return false;

			if(x>=0 && x+dim-1<9)
			{
				if(map[y][x+dim]!='-') return false;
				if(y>=0 && y<9 && map[y+1][x+dim]!='-') return false;
				if(y>0 && y<=9 && map[y-1][x+dim]!='-') return false;
			}

			if(x>0 && x+dim-1<=9)
			{
				if(map[y][x-1]!='-') return false;
				if(y>=0 && y<9 && map[y+1][x-1]!='-') return false;
				if(y>0 && y<=9 && map[y-1][x-1]!='-') return false;
			}

			if(y>=0 && y<9)
				for(i=0; i<dim; i++)
					if(map[y+1][x+i]!='-') return false;

			if(y>0 && y<=9)
				for(i=0; i<dim; i++)
					if(map[y-1][x+i]!='-') return false;
		}

		return true;
	}

	private void insertBoat(int x, int y, int dim, boolean verticale)
	{
		x=Math.abs(x);
		y=Math.abs(y);
			
		if(verticale)
		{
			if(y+dim>MAXDimension) 
				y-=(y+dim)%MAXDimension;

			for(int i=0; i<dim; i++)
				map[i+y][x]='\u25A0';
		}
		else
		{
			if(x+dim>MAXDimension) 
				x-=(x+dim)%MAXDimension;

			for(int i=0; i<dim; i++)
				map[y][i+x]='\u25A0';
		}

		boats[index++]=new Ship(x, y, dim, verticale);
	}

	public boolean isHit(int x, int y)
	{
		if(map[y][x]=='\u25A0')
		{
			for(Ship Ship:boats) 
				if(Ship.checkHit(x, y))
				{
					Ship.setHit(x, y);
					map[y][x]='X';
					return true;
				}
		}

		if(map[y][x]=='-')
			map[y][x]='\u00a7';
			
		return false;
	}

	public boolean isDestroyed(int x, int y)
	{
		if(map[y][x]=='X')
			for(Ship Ship:boats) 
				if(Ship.checkHit(x, y))
					return Ship.getHealth()==0;

		return false;
	}

	public boolean win()
	{
		for(int i=0; i<boats.length; i++) 
			if(boats[i]!=null && boats[i].getHealth()!=0)
				return false;

		return true;
	}

	public void printMapColor()
	{
		final String ANSI_RED_BG = "\u001B[41m";
		final String ANSI_GREEN_BG = "\u001B[42m";
		final String ANSI_BLUE_BG = "\u001B[44m";
		final String ANSI_CYAN_BG = "\u001B[46m";
		final String ANSI_RESET = "\u001B[0m";

		System.out.println("Il tuo campo\t\tCampo avversario\n");
		System.out.print(" ");
		for(int j=0; j<MAXDimension; j++)
			System.out.print(" "+(char)('A'+j));
		System.out.print("  ");

		for(int j=0; j<MAXDimension; j++)
			System.out.print(" "+(char)('A'+j));

		System.out.println();

		for(int i=0; i<MAXDimension; i++)
		{
			System.out.print(i+" ");

			for(int j=0; j<MAXDimension; j++)
				if(map[i][j]=='-')
					System.out.print(ANSI_CYAN_BG+"  ");
				else if(map[i][j]=='X')
					System.out.print(ANSI_RED_BG+"  ");
				else if(map[i][j]=='\u00a7')
					System.out.print(ANSI_BLUE_BG+"  ");
				else
					System.out.print(ANSI_GREEN_BG+"  ");

			System.out.print(ANSI_RESET+"\t");
			
			for(int j=0; j<MAXDimension; j++)
				if(enemyMap[i][j]=='-')
					System.out.print(ANSI_CYAN_BG+"  ");
				else if(enemyMap[i][j]=='X')
					System.out.print(ANSI_RED_BG+"  ");
				else if(enemyMap[i][j]=='\u00a7')
					System.out.print(ANSI_BLUE_BG+"  ");
				else
					System.out.print(ANSI_GREEN_BG+"  ");

			System.out.println(ANSI_RESET);
		}
	}

	public void printMap()
	{
		System.out.println("Il tuo campo\t\tCampo avversario\n");
		System.out.print("  ");
		for(int j=0; j<MAXDimension; j++)
			System.out.print(" "+(char)('A'+j));
		System.out.print("  ");

		for(int j=0; j<MAXDimension; j++)
			System.out.print(" "+(char)('A'+j));

		System.out.println();

		for(int i=0; i<MAXDimension; i++)
		{
			System.out.print(i+" ");

			for(int j=0; j<MAXDimension; j++)
				System.out.print(" "+map[i][j]);

			System.out.print("\t");
			
			for(int j=0; j<MAXDimension; j++)
				System.out.print(" "+enemyMap[i][j]);

			System.out.println();
		}
	}

	public void hitEnemyBoat(int x, int y, boolean isHit)
	{
		if(isHit)
			enemyMap[y][x]='X';
		else
			enemyMap[y][x]='\u00a7';
	}

	public void printMyMap()
	{
		System.out.print(" ");
		for(int j=0; j<MAXDimension; j++)
			System.out.print(" "+(char)('A'+j));

		System.out.println();

		for(int i=0; i<MAXDimension; i++)
		{
			System.out.print(i+" ");

			for(int j=0; j<MAXDimension; j++)
				System.out.print(map[i][j]+" ");

			System.out.println();
		}
	}

	public void printMyMapColor()
	{
		final String ANSI_RED_BG = "\u001B[41m";
		final String ANSI_GREEN_BG = "\u001B[42m";
		final String ANSI_BLUE_BG = "\u001B[44m";
		final String ANSI_CYAN_BG = "\u001B[46m";
		final String ANSI_RESET = "\u001B[0m";

		System.out.print("  ");
		for(int j=0; j<MAXDimension; j++)
			System.out.print(" "+(char)('A'+j));

		System.out.println();

		for(int i=0; i<MAXDimension; i++)
		{
			System.out.print(i+" ");

			for(int j=0; j<MAXDimension; j++)
				if(map[i][j]=='-')
					System.out.print(ANSI_CYAN_BG+"  ");
				else if(map[i][j]=='X')
					System.out.print(ANSI_RED_BG+"  ");
				else if(map[i][j]=='\u00a7')
					System.out.print(ANSI_BLUE_BG+"  ");
				else
					System.out.print(ANSI_GREEN_BG+"  ");

			System.out.println(ANSI_RESET);
		}
	}

	public void inserisciBarca(int dim)
	{
		Scanner scanner=new Scanner(System.in);
		boolean isValidPosition;
		int x, y;
		String input;

		do{
			printMyMap();

			System.out.println("Inserisci barca di lunghezza: "+dim);
			System.out.print("Posizione x (A/J): ");
			x=insertValue('A', 'J');

			System.out.print("Posizione y (0/9): ");
			y=insertValue('0', '9');

			char orientamneto;
			if(dim!=1)
			{
				System.out.print("Oreintamento (O/V): ");
				do
				{
					input=scanner.nextLine();
					if(input.length()==1 && (Character.toUpperCase(input.charAt(0))=='V' || Character.toUpperCase(input.charAt(0))=='O'))
					{
						orientamneto=Character.toUpperCase(input.charAt(0));
						break;
					}
					else
						System.out.println("Input non valido");

				}while(true);
			}
			else
				orientamneto='O';

			// check posizione
			if((orientamneto=='O' || orientamneto=='V') && isAviablePosition(x, y, dim, orientamneto=='O'?false:true))
			{
				isValidPosition=true;
				insertBoat(x, y, dim, orientamneto=='O'?false:true);
				System.out.print("\033[H\033[2J");
				
			}
			else
			{
				isValidPosition = false;
				System.out.print("\033[H\033[2J");
				System.out.println("Posizione non valida");
			}

		}while(!isValidPosition); // verifica se la posizione è libera
		
		scanner.close();
	}

	private int insertValue(Character l, Character r)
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
}