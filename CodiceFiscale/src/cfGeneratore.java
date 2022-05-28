import javax.swing.*;
import javax.swing.event.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

@SuppressWarnings("unused")
public class cfGeneratore extends JFrame implements ActionListener
{
	private CodiceFiscale CF=new CodiceFiscale();

	private JLabel lNome=new JLabel("Nome");
	private JLabel lCognome=new JLabel("Cognome");
	private JLabel lSesso=new JLabel("Sesso");
	private JLabel lAnno=new JLabel("Anno di nascita");
	private JLabel lComune=new JLabel("Comune di nascita");
	
	private JTextField tNome=new JTextField();
	private JTextField tCognome=new JTextField();
	private JTextField result=new JTextField();
	
	private JComboBox<Integer> gCBox;
	private JComboBox<String> mCBox;
	private JComboBox<Integer> aCBox;
	private JComboBox<String> comuniCBox;
	private JComboBox<Character> sessoCBox;
	
	private JButton valida=new JButton("Valida");

	public cfGeneratore()
	{
		super("Generatore codice fiscale");
		setSize(400, 300);
		Container pane=getContentPane();
		setLayout(null);
		
		//calendario
		Integer[] giorni=new Integer[31];
		for(int i=0; i<giorni.length; i++) 
			giorni[i]=i+1;
		gCBox=new JComboBox<>(giorni);

		String[] mesi={"Gennaio", "Febbraio", "Marzo", "Aprile", "Maggio", "Giugno", "Luglio", "Agosto", "Settembre", "Ottobre", "Novembre", "Dicembre"};
		mCBox=new JComboBox<>(mesi);

		Integer[] anni=new Integer[100];
		for(int i=0; i<anni.length; i++) 
			anni[i]=2030-i;	
		aCBox=new JComboBox<>(anni);	

		comuniCBox=new JComboBox<>(elencoComuni());

		Character[] sex={'M', 'F'};
		sessoCBox=new JComboBox<>(sex);
		
		//cognome
		lCognome.setBounds(10, 10, 100, 20);
		pane.add(lCognome);
		tCognome.setBounds(70, 10, 220, 20);
		pane.add(tCognome);

		//nome
		lNome.setBounds(10, 40, 100, 20);
		pane.add(lNome);
		tNome.setBounds(70, 40, 220, 20);
		pane.add(tNome);

		//sesso
		lSesso.setBounds(320, 10, 100, 20);
		pane.add(lSesso);
		sessoCBox.setBounds(315, 40, 50, 20);
		pane.add(sessoCBox);

		//comuni
		lComune.setBounds(10, 70, 150, 20);
		pane.add(lComune);
		comuniCBox.setBounds(120, 70, 170, 20);
		pane.add(comuniCBox);

		//anno
		lAnno.setBounds(10, 100, 100, 20);
		pane.add(lAnno);
		gCBox.setBounds(120, 100, 50, 20);
		pane.add(gCBox);
		mCBox.setBounds(170, 100, 100, 20);
		pane.add(mCBox);
		aCBox.setBounds(270, 100, 70, 20);
		pane.add(aCBox);

		//valida
		valida.setBounds(10, 130, 360, 20);
		pane.add(valida);

		//risultato
		result.setBounds(10, 160, 360, 20);
		pane.add(result);

		//actionCommand
		valida.setActionCommand("Valida");

		//actionListener
		valida.addActionListener(this);
				
		setResizable(false);
		setVisible(true);
		setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
		addWindowListener(new DistruttoreFinestra());
	}

	private String[] elencoComuni()
	{
		String[] elenco=new String[7954];
		String nomeFile="comuni.txt";
		Scanner fin=null;
		try
		{
			fin=new Scanner(new File(nomeFile));
		}
		catch(FileNotFoundException e)
		{
			System.out.print("Errore nell'aprire " + nomeFile);
			System.exit(0);
		}
		
		int i=0;
		while(fin.hasNextLine())
			elenco[i++]=fin.nextLine();

		fin.close();
		return elenco;
	}

	private class DistruttoreFinestra extends WindowAdapter
	{
		public void windowClosing(WindowEvent e) 
		{
			FinestraConferma f=new FinestraConferma();
			f.setVisible(true);
		}
	}

	private class FinestraConferma extends JFrame implements ActionListener
	{
		
		public FinestraConferma() 
		{
			setBounds(200, 200, 200, 100);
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
	
	@Override
	public void actionPerformed(ActionEvent e) 
	{
		Container pane=getContentPane();

		if(e.getActionCommand().equals("Valida"))
		{
			CF.setNome(tNome.getText());
			CF.setCognome(tCognome.getText());
			CF.setAnno((Integer)(aCBox.getSelectedItem()));
			CF.setMese((String)(mCBox.getSelectedItem()));
			CF.setGiorno((Integer)(gCBox.getSelectedItem()));
			CF.setSesso((Character)(sessoCBox.getSelectedItem()));
			String comune=(String)(comuniCBox.getSelectedItem());
			CF.setCodiceComune(comune.substring(comune.length()-4));
			result.setText(CF.generaCodiceFiscale());
		}
	}
	
	public static void main(String[] args)
	{
		cfGeneratore cf=new cfGeneratore();
	}
}