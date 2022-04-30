import javax.swing.*;
import java.awt.*;

class Es8_2 extends JFrame 
{
    Icon ico=new ImageIcon("Rotating_earth_(large).gif");
    JLabel l=new JLabel(ico);

    public Es8_2()  
    {
        super("Es8_2");

        setBounds(100, 100, 200, 200);

        Container pane=getContentPane();
        pane.setLayout(null);

        l.setBounds(45, 30, 100, 100);
        pane.add(l);

        setResizable(false);
        setVisible(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    public static void main(String args[]) 
    {
        new Es8_2();
    }
}