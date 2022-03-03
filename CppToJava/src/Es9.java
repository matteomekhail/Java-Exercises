import java.util.Scanner;
public class Es9 
{
    public static void main(String[] args)
    {
        Scanner cin=new Scanner(System.in);

        String s;
        String find;
        String sost;
        
        System.out.print("Inserisci una parola: ");
        s=cin.next();
        
        System.out.print("Inserisci la parte di parola da sostituire: ");
        find=cin.next();
    
        System.out.print("Inserisci la parola da inserire: ");
        sost=cin.next();
        
        s=s.replace(find, sost);
        
        System.out.print(s);
        cin.close();
    }
}
