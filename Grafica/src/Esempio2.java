import javax.swing.*;

public class Esempio2 extends JFrame
{
    public Esempio2()
    {
        super("esempio 2");
        
        setBounds(100, 100, 300, 200);

        setResizable(false);
        setVisible(true);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
    }

    public static void main(String[] args) 
    {
        new Esempio2();
    }
}