import javax.swing.*;
import java.awt.*;

class Es8_4 extends JFrame 
{
    JLabel l1=new JLabel("Input");
    JLabel l2=new JLabel("Output");
    JTextField tF1=new JTextField("Uno");
    JTextField tF2=new JTextField("Due");
    JButton b1=new JButton("esegui");
    JButton b2=new JButton("pulisci");

    public Es8_4()  
    {
        super("Es8_4");
        
        setBounds(100, 100, 300, 200);

        Container pane=getContentPane();
        pane.setLayout(null);

        l1.setBounds(30, 10, 80, 20);
        l2.setBounds(120, 130, 80, 20);
        b1.setBounds(30, 60, 80, 20);
        b2.setBounds(150, 60, 80, 20);
        tF1.setBounds(90, 10, 80, 20);
        tF2.setBounds(180, 10, 80, 20);

        pane.add(l1);
        pane.add(l2);
        pane.add(b1);
        pane.add(b2);
        pane.add(tF1);
        pane.add(tF2);

        setResizable(false);
        setVisible(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    public static void main(String args[]) 
    {
        new Es8_4();
    }
}