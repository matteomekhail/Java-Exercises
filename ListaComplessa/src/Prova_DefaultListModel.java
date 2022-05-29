import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import java.awt.Font;
import javax.swing.JTextField;
import javax.swing.JScrollPane;
import javax.swing.JList;
import javax.swing.JButton;

import javax.swing.DefaultListModel;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.ListSelectionModel;


public class Prova_DefaultListModel extends JFrame implements ActionListener
{
    private JLabel lblDigitaLaStringa=new JLabel("Digita la stringa da inserire nella Lista:");

	private JTextField textField=new JTextField();

    private JButton inserisciL1=new JButton("Inserisci Dato in Lista Sinistra");
    private JButton inserisciL2=new JButton("Inserisci Dato in Lista Destra");
    private JButton delList1=new JButton("Elimina dati dalla lista");
    private JButton delList2=new JButton("Elimina dati dalla lista");
    private JButton moveToRight=new JButton(">");
    private JButton moveAllToRight=new JButton(">>");
    private JButton moveToLeft=new JButton("<");
    private JButton moveAllToLeft=new JButton("<<");

    private JScrollPane scrollPaneSX=new JScrollPane();
    private JScrollPane scrollPaneDX=new JScrollPane();

	private DefaultListModel<String> listModel_1=new DefaultListModel<String>();
    private DefaultListModel<String> listModel_2=new DefaultListModel<String>();

	private JList<String> list1=new JList<String>(listModel_1);
    private JList<String> list2=new JList<String>(listModel_2);

	public Prova_DefaultListModel() 
    {
		setTitle("Prova Jlist con utilizzo DefaultListModel");
		setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
		setBounds(100, 100, 680, 300);
        setResizable(false);
		JPanel contentPane=new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		contentPane.setLayout(null);
		setContentPane(contentPane);
		
		lblDigitaLaStringa.setFont(new Font("Tahoma", Font.PLAIN, 14));
		lblDigitaLaStringa.setBounds(10, 25, 300, 25);
		contentPane.add(lblDigitaLaStringa);
	
		textField.setBounds(240, 25, 200, 20);
		contentPane.add(textField);
		textField.setColumns(10);
        
		inserisciL1.addActionListener(this);
		inserisciL1.setBounds(450, 15, 205, 20);
		contentPane.add(inserisciL1);

        inserisciL2.addActionListener(this);
		inserisciL2.setBounds(450, 40, 205, 20);
		contentPane.add(inserisciL2);

		scrollPaneSX.setBounds(10, 70, 260, 150);
		contentPane.add(scrollPaneSX);

		scrollPaneDX.setBounds(395, 70, 260, 150);
		contentPane.add(scrollPaneDX);
		
		list1.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
		scrollPaneSX.setViewportView(list1);
		
		list2.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
		scrollPaneDX.setViewportView(list2);
		
		delList1.addActionListener(this);
        delList1.setActionCommand("delList1");
		delList1.setBounds(10, 230, 260, 20);
		contentPane.add(delList1);

		delList2.addActionListener(this);
        delList2.setActionCommand("delList2");
		delList2.setBounds(395, 230, 260, 20);
		contentPane.add(delList2);

        moveToRight.addActionListener(this);
        moveToRight.setActionCommand("moveToRight");
        moveToRight.setBounds(280, 70, 105, 20);
        contentPane.add(moveToRight);

        moveAllToRight.addActionListener(this);
        moveAllToRight.setActionCommand("moveAllToRight");
        moveAllToRight.setBounds(280, 100, 105, 20);
        contentPane.add(moveAllToRight);

        moveToLeft.addActionListener(this);
        moveToLeft.setActionCommand("moveToLeft");
        moveToLeft.setBounds(280, 170, 105, 20);
        contentPane.add(moveToLeft);

        moveAllToLeft.addActionListener(this);
        moveAllToLeft.setActionCommand("moveAllToLeft");
        moveAllToLeft.setBounds(280, 200, 105, 20);
        contentPane.add(moveAllToLeft);

        addWindowListener(new DistruttoreFinestra());

        setVisible(true);
	}

	//METODO PER LA GESTIONE DEGLI EVENTI
	public void actionPerformed(ActionEvent e) 
    {
		if(e.getActionCommand().equals("Inserisci Dato in Lista Sinistra"))	
			if(!textField.getText().equals(""))
            {
				listModel_1.addElement(textField.getText());
                textField.setText("");
            }

        if(e.getActionCommand().equals("Inserisci Dato in Lista Destra"))	
    		if(!textField.getText().equals(""))
            {
				listModel_2.addElement(textField.getText());
                textField.setText("");
            }

		if(e.getActionCommand().equals("delList1"))	
			listModel_1.clear();

        if(e.getActionCommand().equals("delList2"))	
			listModel_2.clear();

		if(e.getActionCommand().equals("moveToRight"))	
			if(!list1.isSelectionEmpty())
			{
				int Ind=list1.getSelectedIndex();
                listModel_2.addElement(listModel_1.getElementAt(Ind));
				listModel_1.removeElementAt(Ind);
			}

        if(e.getActionCommand().equals("moveToLeft"))	
			if(!list2.isSelectionEmpty())
			{
				int Ind=list2.getSelectedIndex();
                listModel_1.addElement(listModel_2.getElementAt(Ind));
				listModel_2.removeElementAt(Ind);
			}

        if(e.getActionCommand().equals("moveAllToRight"))
        {
            while(!listModel_1.isEmpty())
            {
                listModel_2.addElement(listModel_1.getElementAt(0));
                listModel_1.remove(0);
            }
        }

        if(e.getActionCommand().equals("moveAllToLeft"))
        {
            while(!listModel_2.isEmpty())
            {
                listModel_1.addElement(listModel_2.getElementAt(0));
                listModel_2.remove(0);
            }
        }

        //focus sempre su il textField
        textField.requestFocus();
	}

	public static void main(String[] args) 
    {
		new Prova_DefaultListModel();
	}
}
