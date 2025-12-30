package Infos;
import java.awt.*;
import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Info3 extends JFrame {
    private static final long serialVersionUID = 1L;

    private JLabel lbImgDev;

    public Info3() {
        this.setTitle("Curiosidade Caracol");
        this.setSize(607, 419);
        this.setResizable(false);
        this.setLocationRelativeTo(null);
        

       
        lbImgDev = new JLabel(new ImageIcon(getClass().getResource("/Background/curiosidade3.png")));
        lbImgDev.setBounds(0, 0, 800, 600);
        add(lbImgDev);
        
        Icon Proximo = new ImageIcon(getClass().getResource("/Package/btProximo2.png"));
        
    	JButton btProximo = new JButton(Proximo);
    	btProximo.setBounds(220, 330, 170, 50);

    	btProximo.setBorderPainted(false);
		btProximo.setContentAreaFilled(false);
		btProximo.setFocusPainted(false);
		btProximo.setOpaque(false);

        lbImgDev.add(btProximo);
        
btProximo.addActionListener(new ActionListener() {
            
            public void actionPerformed(ActionEvent e) {
                dispose();
            }
        });
        setVisible(true);

      
    }

    public static void main(String[] args) {
    	Info3 Info3 = new Info3();
    }
    }