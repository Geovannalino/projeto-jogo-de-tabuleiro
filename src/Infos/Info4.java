package Infos;
import java.awt.*;
import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Info4 extends JFrame {
    private static final long serialVersionUID = 1L;

    private JLabel lbImgDev;

    public Info4() {
        this.setTitle("Curiosidade Enguia");
        this.setSize(607, 419);
        this.setResizable(false);
        this.setLocationRelativeTo(null);
        

       
        lbImgDev = new JLabel(new ImageIcon(getClass().getResource("/Background/curiosidade4.png")));
        lbImgDev.setBounds(0, 0, 800, 600);
        add(lbImgDev);

        Icon Proximo = new ImageIcon(getClass().getResource("/Package/btProximo.png"));
        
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
    	Info4 Info4 = new Info4();
    }
    }