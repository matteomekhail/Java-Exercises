import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class DistruttoreFinestra extends WindowAdapter
{
    public void windowClosing(WindowEvent e) 
    {
        FinestraConferma f=new FinestraConferma();
        f.setVisible(true);
    }
}
