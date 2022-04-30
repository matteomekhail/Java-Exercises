import javax.swing.*;
import java.awt.*;

class Esempio4 extends JFrame 
{
    JTextField t1=new JTextField();
    JTextField t2=new JTextField();
    JLabel e=new JLabel("input:");
    JButton b1=new JButton("Esegui");
    Icon ico=new ImageIcon("Rotating_earth_(large).gif");
    JButton b2=new JButton(ico);

    public Esempio4() 
    {
        super("esempio 4");
        
        setBounds(100,100,280,200);

        Container cpane=getContentPane();
        cpane.setLayout(null);

        e.setBounds(30,20,60,20);
        t1.setBounds(80,20,80,20);
        t2.setBounds(170,20,80,20);
        b1.setBounds(80,60,80,80);
        b2.setBounds(170,60,80,80);

        cpane.add(e);
        cpane.add(t1);
        cpane.add(t2);
        cpane.add(b1);
        cpane.add(b2);

        setResizable(false);
        setVisible(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    public static void main(String[] args) 
    {
        new Esempio4();
    }
}