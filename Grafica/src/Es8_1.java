import javax.swing.*;
import java.awt.*;

class Es8_1 extends JFrame 
{
    JLabel l1=new JLabel("Campo 1");
    JLabel l2=new JLabel("Campo 2");
    JLabel l3=new JLabel("Campo 3");

    public Es8_1() 
    {
        super("Es8.1");

        setBounds(100,100,300,200);
        
        Container pane=getContentPane();
        pane.setLayout(null);

        l1.setBounds(0, 0, 80, 20);
        l2.setBounds(100, 0, 80, 20);
        l3.setBounds(200, 0, 80, 20);

        pane.add(l1);
        pane.add(l2);
        pane.add(l3);

        setResizable(false);
        setVisible(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
    
    public static void main(String args[]) 
    {
       new Es8_1();
    }
}