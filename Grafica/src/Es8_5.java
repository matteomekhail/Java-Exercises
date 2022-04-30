import javax.swing.*;
import java.awt.*;

class Es8_5 extends JFrame 
{
    JLabel l1=new JLabel("Input");
    JLabel l2=new JLabel("Output");
    JTextField tF1=new JTextField("Uno");
    JTextField tF2=new JTextField("Due");
    JButton b1=new JButton("esegui");
    JButton b2=new JButton("pulisci");

    public Es8_5()  
    {
        super("Es8_5");
        setBounds(100, 100, 300, 200);

        Container pane=getContentPane();
        pane.setLayout(new FlowLayout());

        pane.add(l1);
        pane.add(tF1);
        pane.add(tF2);
        pane.add(b1);
        pane.add(b2);
        pane.add(l2);

        setResizable(true);
        setVisible(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    public static void main(String args[]) 
    {
        new Es8_5();
    }
}