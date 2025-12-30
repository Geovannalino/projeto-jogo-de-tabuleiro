package Retornar;
import java.awt.*;
import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Retornar1 extends JFrame {
    private static final long serialVersionUID = 1L;

    private JLabel lbImgDev;

    public Retornar1() {
        this.setTitle("Retornar");
        this.setSize(507, 310);
        this.setResizable(false);
        this.setLocationRelativeTo(null);
        

       
        lbImgDev = new JLabel(new ImageIcon(getClass().getResource("/Background/retornarcaracol.png")));
        lbImgDev.setBounds(0, 0, 800, 600);
        add(lbImgDev);

        Icon Proximo = new ImageIcon(getClass().getResource("/Package/btProximo.png"));
        
    	JButton btProximo = new JButton(Proximo);
    	btProximo.setBounds(220, 340, 170, 20);

    	btProximo.setBorderPainted(false);
		btProximo.setContentAreaFilled(false);
		btProximo.setFocusPainted(false);
		btProximo.setOpaque(false);

        lbImgDev.add(btProximo);
        setVisible(true);
    }

   public static void main(String[] args) {
	Retornar1 Retornar1 = new Retornar1();
}
}





