package View;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.image.BufferedImage;
import javax.swing.*;

import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;

public class EntrarJG extends JFrame {

    private JComboBox<String> cbSelecionar;
    private JLabel lbTitulo, lbFundo, lbLogo, lbSelecionar;
    private JButton btEntrar;
    private int qtdJogadores;


    


    public EntrarJG() {
		setTitle("Jogo");
		setSize(815, 638);
	    setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setResizable(false);
        setLayout(null);

        lbFundo = new JLabel(new ImageIcon(getClass().getResource("/Background/FDentrarJG.png")));
        lbFundo.setBounds(0,0, 800, 600);
        add(lbFundo);

       
        lbSelecionar = new JLabel("SELECIONE");
        lbSelecionar.setForeground(Color.WHITE);
        lbSelecionar.setFont(new Font("Comic Sans MS", Font.BOLD, 25));
        lbSelecionar.setBounds(325, 240, 600, 100); 
        lbFundo.add(lbSelecionar);


        
        cbSelecionar = new JComboBox<>(new String[]{"2", "3", "4"});
        cbSelecionar.setBackground(new Color (135,206,235));
        cbSelecionar.setBorder(BorderFactory.createLineBorder(Color.BLACK, 1, true));
        cbSelecionar.setBounds(320, 320, 170, 45);
        lbFundo.add(cbSelecionar);
        
Icon Entrar = new ImageIcon(getClass().getResource("/Package/btEntrarJG.png"));
        
		JButton btEntrar = new JButton(Entrar);
		btEntrar.setBounds(235, 410, 350, 100);
		
		btEntrar.setBorderPainted(false);
		btEntrar.setContentAreaFilled(false);
		btEntrar.setFocusPainted(false);
		btEntrar.setOpaque(false);
		lbFundo.add(btEntrar);
        
        JButton btnFechar = new JButton("Voltar");
        btnFechar.setFont(new Font("Arial", Font.BOLD, 16));
        btnFechar.addActionListener(new ActionListener() {
  		
  		@Override
  		public void actionPerformed(ActionEvent e) {
  			// TODO Auto-generated method stub
  				int resposta = JOptionPane.showConfirmDialog(null, "Tem certeza que deseja voltar para o menu inicial?", "Confirmação", JOptionPane.YES_NO_OPTION);
  			
  				if (resposta == JOptionPane.YES_OPTION) {
  					Menu menu = new Menu();
  					menu.setVisible(true);
  					 dispose();
  		}
  			
  			
  		}
  	});    
        btnFechar.setBounds(0, 0, 100, 75);
        add(btnFechar);
        
        btEntrar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent event) { 		
                qtdJogadores = Integer.parseInt((String) cbSelecionar.getSelectedItem());
                new Tabuleiro(qtdJogadores).setVisible(true);
                dispose();
            }
            
            
        });
       


        setVisible(true);
    }
    
   

            public void actionPerformed(ActionEvent e) {
                // NÃ£o estÃ¡ sendo utilizado no momento, mas precisa ser implementado
            	
            	  
            }
        }
        