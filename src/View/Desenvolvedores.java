package View;

import java.awt.*;
import javax.swing.*;

public class Desenvolvedores extends JFrame {
    private static final long serialVersionUID = 1L;

    private JLabel lbImgDev;

    public Desenvolvedores() {
        this.setTitle("Desenvolvedores");
        this.setSize(815, 638);
        this.setResizable(false);
        this.setLocationRelativeTo(null);
        

       
        lbImgDev = new JLabel(new ImageIcon(getClass().getResource("/Background/Devs.png")));
        lbImgDev.setBounds(0, 0, 800, 600);
        add(lbImgDev);

        setVisible(true);
    }

   
}
