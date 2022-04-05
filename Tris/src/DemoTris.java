import java.util.Scanner;
import java.util.InputMismatchException;

public class DemoTris 
{
    public static void main(String[] args) 
    {
        GiocoDelTris game=new GiocoDelTris();
        Scanner input=new Scanner(System.in);

        int x, y, cont=1;
        boolean turno=true;
        
        do
        {
            try
            {
                x=input.nextInt();
                y=input.nextInt();
            }
            catch(InputMismatchException e)
            {
                x=y=10;
                input.next();
            }

            while(!game.verificaMossa(x, y))
            {
                try
                {
                    x=input.nextInt();
                    y=input.nextInt();
                }
                catch(InputMismatchException e)
                {
                    x=y=10;
                    input.next();
                }
            }

            game.inserisciMossa(turno?'x':'o', x, y);

            turno=!turno;

            game.stampaCampo();

        }while(!game.verificaVincita() && cont++<9);

        if(cont<9)
            System.out.println("Ha vinto il giocatore: " + (turno?'o':'x'));
        else
            System.out.println("Parità");

        input.close();
    }
}