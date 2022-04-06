import java.util.Scanner;
public class DemoComboBox 
{
	public static void main(String[] args) 
	{
		Scanner input=new Scanner(System.in);
		ComboBox cBox=new ComboBox();

		char pos='f';

		for(int i=0; i<5; i++)
			cBox.enque(input.nextLine());
		
		cBox.print();

		System.out.println(cBox.autocomplete(input.nextLine()));

		while(true)
		{
			pos=input.nextLine().charAt(0);
			if(pos=='u')
				break;
				
			System.out.println(cBox.move(pos));
		}
			

		input.close();
	}
}
