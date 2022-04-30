import javax.swing.*;
import java.awt.*;

class Esempio3 extends JFrame 
{
    JTextField testo=new JTextField();

    public Esempio3() 
    {
        super("esempio 3");

        setBounds(100,100,300,200);

        Container cpane=getContentPane();
        cpane.setLayout(null);
        testo.setBounds(50,50,60,20);
        cpane.add(testo);

        setResizable(false);
        setVisible(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
    
    public static void main(String args[]) 
    {
        new Esempio3();
    }
}