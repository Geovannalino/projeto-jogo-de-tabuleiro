
package View;

import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;

import javax.swing.ImageIcon;
import javax.swing.*;

public class Ajuda2 extends JFrame{

    private static final long serialVersionUID = 1L;
    private JLabel lbFundoRegras;

    public Ajuda2() {
        this.setTitle("Regras do jogo");
        this.setSize(815, 638);
        this.setResizable(false);
        this.setLocationRelativeTo(null);

        lbFundoRegras = new JLabel(new ImageIcon(getClass().getResource("/Background/FundoRegras2.png")));
        lbFundoRegras.setBounds(0, 0, 800, 600);
        add(lbFundoRegras);

        setVisible(true);
    }
   
}
