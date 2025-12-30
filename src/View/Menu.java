package View;


import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.BorderFactory;
import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.SwingConstants;
import javax.swing.WindowConstants;
 
public class Menu extends JFrame {
    private static final long serialVersionUID = 1L;
 
    private JLabel lbAquadeia, lbDesc, lbImgFundo;
    private JButton btJogar, lbFundo;
 
    public Menu() {
		setTitle("Menu");
		setSize(1366, 768);
	    setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setResizable(false);
        setLayout(null);
 
        
        setLayout(null);
   
        //img Fundo
        lbImgFundo = new JLabel(new ImageIcon(getClass().getResource("/Package/FUNDOMENU.jpg")));
        lbImgFundo.setBounds(0, 0, 1366, 768);
        add(lbImgFundo);
        
        lbAquadeia = new JLabel(new ImageIcon(getClass().getResource("/Package/Aquadeia2.png")));
        lbAquadeia.setBounds(270, 100, 800, 430);
        add(lbAquadeia);
        
        lbDesc = new JLabel(new ImageIcon(getClass().getResource("/Package/desc.png")));
        lbDesc.setBounds(270, 100, 800, 200);
        add(lbDesc);
        
        Icon Sair = new ImageIcon(getClass().getResource("/Package/Sair.png"));
		Icon Regras = new ImageIcon(getClass().getResource("/Package/Regras.png"));
		Icon Creditos = new ImageIcon(getClass().getResource("/Package/Creditos.png"));
		Icon Iniciar = new ImageIcon(getClass().getResource("/Package/btInciar.png"));
        
		JButton btJogar = new JButton(Iniciar);
		btJogar.setBounds(170, 550, 1000, 100);
		
		btJogar.setBorderPainted(false);
		btJogar.setContentAreaFilled(false);
		btJogar.setFocusPainted(false);
		btJogar.setOpaque(false);
		add(btJogar);
		
		JButton btSair = new JButton(Sair);
		btSair.setBounds(5, 5, 173, 40);
		
		btSair.setBorderPainted(false);
		btSair.setContentAreaFilled(false);
		btSair.setFocusPainted(false);
		btSair.setOpaque(false);
		add(btSair);
		
		JButton btRegras = new JButton(Regras);
		btRegras.setBounds(205, 5, 173, 40);
		
		btRegras.setBorderPainted(false);
		btRegras.setContentAreaFilled(false);
		btRegras.setFocusPainted(false);
		btRegras.setOpaque(false);
		add(btRegras);
		
		JButton btCredito = new JButton(Creditos);
		btCredito.setBounds(405, 5, 173, 40);
		
		btCredito.setBorderPainted(false);
		btCredito.setContentAreaFilled(false);
		btCredito.setFocusPainted(false);
		btCredito.setOpaque(false);
		add(btCredito);
       
 
        //botão Sair
        btSair.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.exit(0);
            }
        });
 
        //botão Desenvolvedores
        btCredito.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent event) {
                Desenvolvedores frmAlu = new Desenvolvedores();
                frmAlu.setVisible(true);
            }
        });
 
        //botão Regras
        btRegras.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent event) {
                Ajuda FrmAju = new Ajuda();
                FrmAju.setVisible(true);
            }
        });
        
        btJogar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent event) {
                EntrarJG EntrarJG = new EntrarJG();
                EntrarJG.setVisible(true);
               
            }
        });
        
        getContentPane().setComponentZOrder( lbImgFundo, getContentPane().getComponentCount() - 1);

        getContentPane().setComponentZOrder(btJogar, 0);

 
        this.setVisible(true);
    }
}