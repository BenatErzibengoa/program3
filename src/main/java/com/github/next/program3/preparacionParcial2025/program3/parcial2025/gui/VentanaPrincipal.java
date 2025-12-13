package com.github.next.program3.preparacionParcial2025.program3.parcial2025.gui;

import java.awt.EventQueue;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.border.EmptyBorder;

import com.github.next.program3.preparacionParcial2025.program3.parcial2025.datos.Jedi;
import com.github.next.program3.preparacionParcial2025.program3.parcial2025.datos.Mercenario;
import com.github.next.program3.preparacionParcial2025.program3.parcial2025.datos.Personaje;
import com.github.next.program3.preparacionParcial2025.program3.parcial2025.datos.Sith;
import com.github.next.program3.preparacionParcial2025.program3.parcial2025.datos.UsuarioDeLaFuerza;

public class VentanaPrincipal extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private String[] personajes;
	private DefaultListModel<Personaje>modeloPersonajes;
	private JList<Personaje> listaPersonajes;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					VentanaPrincipal frame = new VentanaPrincipal();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public VentanaPrincipal() {
		
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
    	setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setTitle("Archivo de Personajes - Consejo Jedi");
        setBounds(100, 100, 406, 352);
       
    	JLabel lblBienvenida = new JLabel("Bienvenido al archivo del Consejo Jedi");
		lblBienvenida.setBounds(92, 1, 244, 13);
		contentPane.add(lblBienvenida);
        
    	modeloPersonajes=new DefaultListModel<>();
    	listaPersonajes = new JList<Personaje>(modeloPersonajes);
    	listaPersonajes.setBounds(23, 46, 100, 100);
    	contentPane.add(listaPersonajes);
    	listaPersonajes.getSelectedIndex();
    	JScrollPane scrollpane=new JScrollPane(listaPersonajes);
    	scrollpane.setBounds(20, 20, 200, 250);
    	contentPane.add(scrollpane);
    	inicializarDatos();
    	
    	JButton btnVerEquipo = new JButton("VER EQUIPO");
    	btnVerEquipo.addActionListener(new ActionListener() {
    		public void actionPerformed(ActionEvent e) {
    			Personaje p=listaPersonajes.getSelectedValue();
    			VentanaLogin nuevaVentana=new VentanaLogin(VentanaPrincipal.this,(Jedi)p);
    			nuevaVentana.setVisible(true);
    			VentanaPrincipal.this.setVisible(false);
    			dispose();
    		}
    	});
    	
    	btnVerEquipo.setBounds(259, 56, 123, 21);
    	contentPane.add(btnVerEquipo);
    	btnVerEquipo.setEnabled(false);
    	
    	JLabel lbl1 = new JLabel("Nombre: ");
    	lbl1.setBounds(259, 98, 66, 13);
    	contentPane.add(lbl1);
    	
    	JLabel lblNombre = new JLabel("");
    	lblNombre.setBounds(291, 120, 77, 13);
    	contentPane.add(lblNombre);
    	
    	JLabel lbl2 = new JLabel("Vida:");
    	lbl2.setBounds(259, 146, 45, 13);
    	contentPane.add(lbl2);
    	
    	JLabel lblVida = new JLabel("");
    	lblVida.setBounds(291, 169, 45, 13);
    	contentPane.add(lblVida);
    	
    	JLabel lbl3 = new JLabel("Tipo:");
    	lbl3.setBounds(259, 194, 45, 13);
    	contentPane.add(lbl3);
    	
    	JLabel lblTipo = new JLabel("");
    	lblTipo.setBounds(291, 215, 77, 13);
    	contentPane.add(lblTipo);
    	
    	JLabel lbl4 = new JLabel("PoderOscuro:");
    	lbl4.setBounds(248, 238, 101, 13);
    	contentPane.add(lbl4);
    	
    	JLabel lblPoderOscuro = new JLabel("");
    	lblPoderOscuro.setBounds(259, 257, 123, 13);
    	contentPane.add(lblPoderOscuro);
    	JLabel lblFuerza = new JLabel("");
		lblFuerza.setBounds(151, 280, 231, 13);
		contentPane.add(lblFuerza);
    	
    	listaPersonajes.addListSelectionListener(e->{
			if (!e.getValueIsAdjusting()) {
				int index=listaPersonajes.getSelectedIndex();
				Personaje p= listaPersonajes.getSelectedValue();
				if(p instanceof Jedi) {
					btnVerEquipo.setEnabled(index != -1);
					Jedi j=(Jedi)p;
					lblNombre.setText(j.getNombre());
					lblVida.setText(String.valueOf(j.getVida()));
					lblTipo.setText("Jedi");
					lbl4.setVisible(false);
				}
				else if(p instanceof Sith) {
					Sith s=(Sith)p;
					lblNombre.setText(s.getNombre());
					lblVida.setText(String.valueOf(s.getVida()));
					lblTipo.setText("Sith");
					lbl4.setVisible(true);
					lblPoderOscuro.setVisible(true);
					lblPoderOscuro.setText(String.valueOf(s.getPoderOscuro()));
					btnVerEquipo.setEnabled(false);
					
					
				}
				else if(p instanceof Mercenario) {
					Mercenario m=(Mercenario)p;
					lblNombre.setText(m.getNombre());
					lblVida.setText(String.valueOf(m.getVida()));
					lblTipo.setText("Mercenario");
					lbl4.setVisible(false);
					lblPoderOscuro.setVisible(false);
					btnVerEquipo.setEnabled(false);
				}
				
				if(p instanceof UsuarioDeLaFuerza) {
					UsuarioDeLaFuerza usuarioFuerza = (UsuarioDeLaFuerza)p;
					//Para desbloquear el metodo tenemos que especificar que p es tipo USUARIODELAFUERZA, es decir, debemos de usar CASTING
					lblFuerza.setText(usuarioFuerza.usarFuerza()); 
					lblFuerza.setVisible(true);
				}
				else {
					lblFuerza.setVisible(false);
				}
				// FORMA MAS SENCILLA: lblFuerza.setVisible(p instanceof UsuarioDeLaFuerza);
			}
		});
    	
  
    }

    private DefaultListModel<Personaje> inicializarDatos() {
      Jedi luke = new Jedi("Luke Skywalker", 100, "Sable azul");
      luke.setEquipo(new String[] { "Sable de luz azul", "X-Wing", "R2-D2" });
      modeloPersonajes.addElement(luke);
//      
//      Jedi prueba = new Jedi("nombre", 100, "1234");
//      prueba.setEquipo(new String[] { "Sable de luz azul", "X-Wing", "R2-D2" });
//      modeloPersonajes.addElement(prueba);

      Jedi obiwan = new Jedi("Obi-Wan Kenobi", 95, "Sable azul");
      obiwan.setEquipo(new String[] { "Sable de luz azul", "Interceptor Jedi", "Holocron" });
      modeloPersonajes.addElement(obiwan);

      Sith vader = new Sith("Darth Vader", 120, "Ahorque de la Fuerza");
      modeloPersonajes.addElement(vader);

      Sith sidious = new Sith("Darth Sidious", 110, "Rayos de la Fuerza");
      modeloPersonajes.addElement(sidious);

      Mercenario boba = new Mercenario("Boba Fett", 90, "Slave I");
      modeloPersonajes.addElement(boba);

      Mercenario mando = new Mercenario("Din Djarin", 85, "Razor Crest");
      modeloPersonajes.addElement(mando);
	return modeloPersonajes;
 }
}

