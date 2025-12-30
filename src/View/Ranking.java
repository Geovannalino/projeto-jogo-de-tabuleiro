package View;

import javax.swing.*;
import java.awt.*;
import java.util.HashMap;
import java.util.Map;

public class Ranking extends JFrame {
    private Map<String, Integer> jogadores;
    
    public Ranking() {
        this.jogadores = new HashMap<>();
        configurarTela();
        criarComponentes();
  
    }
    
    private void configurarTela() {
    	
	    ImageIcon backgroundIcon = new ImageIcon(getClass().getResource("/Background/BackgroundRanking.png"));
    	
        setTitle("Aquadeia - Ranking");
        setSize(800, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setResizable(false);
        
        JLabel background = new JLabel(backgroundIcon);

        background.setBounds(0, 0, 800, 600);    
        
        
    }
    
    private void criarComponentes() {

        JPanel panel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
       
                g.setColor(new Color(173, 216, 230)); // Azul claro
                g.fillRect(0, 0, getWidth(), getHeight());
            }
        };
    
        
        // Botão fechar
        JButton btnFechar = new JButton("Fechar");
        btnFechar.setFont(new Font("Arial", Font.BOLD, 16));
        btnFechar.addActionListener(e -> dispose());
        

       
        
        add(panel);
    }
    
 
    public void adicionarJogador(String nome, int casa) {
        jogadores.put(nome, casa);
        atualizarRanking();
    }
    


    private void atualizarRanking() {
   
        String[] nomes = new String[jogadores.size()];
        int[] posicoes = new int[jogadores.size()];

        int i = 0;
        for (String nome : jogadores.keySet()) {
            nomes[i] = nome;
            posicoes[i] = jogadores.get(nome);
            i++;
        }

    
        for (int a = 0; a < posicoes.length - 1; a++) {
            for (int b = a + 1; b < posicoes.length; b++) {
                if (posicoes[b] > posicoes[a]) {
                    int tempPos = posicoes[a];
                    posicoes[a] = posicoes[b];
                    posicoes[b] = tempPos;

                    String tempNome = nomes[a];
                    nomes[a] = nomes[b];
                    nomes[b] = tempNome;
                }
            }
        }

        
        getContentPane().removeAll();

       
        ImageIcon backgroundIcon = new ImageIcon(getClass().getResource("/Background/BackgroundRanking.png"));
        JLabel background = new JLabel(backgroundIcon);
        background.setBounds(0, 0, 800, 600);
        getContentPane().add(background);

    
        int y = 195; 
        for (int j = 0; j < nomes.length; j++) {
            JLabel lbl = new JLabel(nomes[j] + " - Casa " + posicoes[j]);
            lbl.setFont(new Font("Arial", Font.BOLD, 22));
            lbl.setForeground(Color.WHITE); 
            lbl.setBounds(230, y, 400, 30);
            
            background.add(lbl); 
            
            y += 60; 
        }

        repaint();
    }

    	    


    
    
    // Método para exibir o ranking
    public void exibirRanking() {
    	setVisible(true);
    }
    

}