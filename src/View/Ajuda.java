package View;

import javax.swing.border.EmptyBorder;

import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.*;

public class Ajuda extends JFrame{

    private static final long serialVersionUID = 1L;
    private JLabel lbFundoRegras;
    

    public Ajuda() {
        this.setTitle("Regras do jogo");
        this.setSize(815, 638);
        this.setResizable(false);
        this.setLocationRelativeTo(null);

        lbFundoRegras = new JLabel(new ImageIcon(getClass().getResource("/Background/FundoRegras1.png")));
        lbFundoRegras.setBounds(0, 0, 800, 600);
        lbFundoRegras.setLayout(null);
        add(lbFundoRegras);
        
        Icon Proximo = new ImageIcon(getClass().getResource("/Package/btProximo.png"));
        
		JButton btProximo = new JButton(Proximo);
		btProximo.setBounds(568, 510, 160, 60);
		
		
		btProximo.setBorderPainted(false);
		btProximo.setContentAreaFilled(false);
		btProximo.setFocusPainted(false);
		btProximo.setOpaque(false);

        lbFundoRegras.add(btProximo);

        setVisible(true);
        
        btProximo.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent event) {
                Ajuda2 Ajuda2 = new Ajuda2();
                Ajuda2.setVisible(true);
                dispose();
            }
        });

    }
   
}
