import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class FinestraConferma extends JFrame implements ActionListener
{
    
    public FinestraConferma() 
    {
        setBounds(200, 200, 200, 100);
        getContentPane().setBackground(Color.WHITE);
        setLayout(new FlowLayout());
        
        JLabel messaggio=new JLabel("Sei sicuro di voler uscire?");
        add(messaggio);

        JButton esci=new JButton("Si");
        esci.setActionCommand("Si");
        esci.addActionListener(this);
        add(esci);

        JButton annulla=new JButton("No");
        annulla.setActionCommand("No");
        annulla.addActionListener(this);
        add(annulla);
    }

    public void actionPerformed(ActionEvent e) 
    {
        if(e.getActionCommand().equals("Si"))
            System.exit(0);
        
        if(e.getActionCommand().equals("No"))
            dispose();
    }
}
