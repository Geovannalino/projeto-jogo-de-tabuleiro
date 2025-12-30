package View;

import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Random;

import javax.swing.Icon;
import javax.swing.ImageIcon;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;

import Padrao.AplicacaoTabuleiro;
import Perguntas.Pergunta1;
import Perguntas.Pergunta1p2;
import Perguntas.Pergunta1p3;
import Perguntas.Pergunta1p4;
import Perguntas.Pergunta2;
import Perguntas.Pergunta2p2;
import Perguntas.Pergunta2p3;
import Perguntas.Pergunta2p4;
import Perguntas.Pergunta3;
import Perguntas.Pergunta3p2;
import Perguntas.Pergunta3p3;
import Perguntas.Pergunta3p4;
import Perguntas.Pergunta4;
import Perguntas.Pergunta4p2;
import Perguntas.Pergunta4p3;
import Perguntas.Pergunta4p4;
import Perguntas.Pergunta5;
import Perguntas.Pergunta5p2;
import Perguntas.Pergunta5p3;
import Perguntas.Pergunta5p4;
import Perguntas.Pergunta6;
import Perguntas.Pergunta6p2;
import Perguntas.Pergunta6p3;
import Perguntas.Pergunta6p4;
import Infos.Info1;
import Infos.Info2;
import Infos.Info3;
import Infos.Info4;
import Infos.Info5;
import Infos.Info6;
import Infos.Info7;
import Infos.Info8;
import Infos.Info9;



import javax.swing.*;



public class Tabuleiro extends JFrame {

	private static final long serialVersionUID = 1L;
	private JLabel lbJogar;
	public JLabel p1;
	public JLabel p2;
	public JLabel p3;
	public JLabel p4;
	public int novaPosicao;
	public String nomeJogador4;
	private int turnoAtual = 1;
	private int posicaoP1 = 0, posicaoP2 = 0, posicaoP3 = 0, posicaoP4 = 0;
	private JButton btDado, btTurnoImg;
	private JLabel lbTurno, btInicio, lbN1, lbN2, lbN3, lbN4, lbN5, lbN6, lbN7, lbN8, lbN9, lbN10, lbN11, lbN12, lbN13, lbN14, lbN15; 
					
	private JLabel lbImagem, btMostrador, lbImgInicio, lbImgFim, lbImgEstrela1, lbImgEstrela2, lbImgEstrela3, 
	lbImgEstrela4, lbImgEstrela5, lbImgEstrela6,  lbImgSeta1, lbImgSeta2,  lbImgBolha1, lbImgBolha2, lbImgBolha3, lbImgBolha4, 
	lbImgBolha5,  lbImgCaveira1, lbImgCaveira2;
	
	private int posicaoPersonagem1;
	private int posicaoPersonagem2;
	private int posicaoPersonagem3;
	private int posicaoPersonagem4;
	private Ranking ranking;
	
	public Tabuleiro(int qtdJogadores){
									/*getClass().getResource servem para ajustar automaticamente o diretório da imagem, 
									 * independente do computador da pessoa
									*/
		Icon lbFace1 = new ImageIcon(getClass().getResource("/Package/Face 1.png"));
		Icon lbFace2 = new ImageIcon(getClass().getResource("/Package/Face 2.png"));
		Icon lbFace3 = new ImageIcon(getClass().getResource("/Package/Face 3.png"));
		Icon lbFace4 = new ImageIcon(getClass().getResource("/Package/Face 4.png"));
		Icon lbFace5 = new ImageIcon(getClass().getResource("/Package/Face 5.png"));
		Icon lbFace6 = new ImageIcon(getClass().getResource("/Package/Face 6.png"));
	    ImageIcon backgroundIcon = new ImageIcon(getClass().getResource("/Package/FundoTabu3.png"));

		
	    Icon caracol = new ImageIcon(getClass().getResource("/Package/Caracol.png"));
		Icon Enguia = new ImageIcon(getClass().getResource("/Package/Enguia.png"));
		Icon Peixe = new ImageIcon(getClass().getResource("/Package/Peixe.png"));
		Icon Urso = new ImageIcon(getClass().getResource("/Package/Urso.png"));
		Icon Mostrador = new ImageIcon(getClass().getResource("/Package/lbMostrador.png"));
		

		
		setTitle("Jogo");
		setSize(1366, 768);
	    setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setResizable(false);
        setLayout(null);


     JLabel background = new JLabel(backgroundIcon);
     background.setLayout(null);
     background.setBounds(0, 0, 1366, 768); 
     background.setOpaque(false);
     add(background);
        
     btDado=new JButton("");
     btDado.setBounds(100, 400, 100, 100);
     btDado.setIcon(lbFace6);
     btDado.setToolTipText("Clique para Jogar");
     btDado.addActionListener(new ActionListener() {
    	    @Override
    	    public void actionPerformed(ActionEvent e) {
    	        btDado.setEnabled(false); // impede múltiplos cliques durante a animação

    	        Random random = new Random();
    	        int casas = random.nextInt(6) + 1; // número de 1 a 6

    	        Icon[] faces = { lbFace1, lbFace2, lbFace3, lbFace4, lbFace5, lbFace6 };

    	        // Timer para girar o dado rapidamente
    	        Timer animacaoDado = new Timer(200, null);
    	        final int[] contador = {0};
    	        animacaoDado.addActionListener(new ActionListener() {
    	            @Override
    	            public void actionPerformed(ActionEvent ev) {
    	                contador[0]++;
    	                btDado.setIcon(faces[random.nextInt(6)]); // mostra face aleatória

    	                if (contador[0] >= 10) { // depois de 10 trocas (~1 segundo)
    	                    animacaoDado.stop();
    	                    // mostra o resultado final
    	                    btDado.setIcon(faces[casas - 1]);
    	                    btDado.setEnabled(true);

    	                    // agora sim move o jogador
    	                    moverJogadorEAvancarTurno(casas);
    	                }
    	            }
    	        });
    	        animacaoDado.start();
    	    }

    	    private void moverJogadorEAvancarTurno(int resultado) {
    	        switch (turnoAtual) {
    	            case 1:
    	                posicaoP1 = moverJogador1(p1, posicaoP1, resultado, "Jogador 1");
    	                turnoAtual++;
    	                break;
    	            case 2:
    	                if (qtdJogadores >= 2)
    	                    posicaoP2 = moverJogador2(p2, posicaoP2, resultado, "Jogador 2");
    	                turnoAtual++;
    	                break;
    	            case 3:
    	                if (qtdJogadores >= 3)
    	                    posicaoP3 = moverJogador3(p3, posicaoP3, resultado, "Jogador 3");
    	                turnoAtual++;
    	                break;
    	            case 4:
    	                if (qtdJogadores >= 4)
    	                    posicaoP4 = moverJogador4(p4, posicaoP4, resultado, "Jogador 4");
    	                turnoAtual = 1;
    	                break;
    	        }

    	        if (turnoAtual > qtdJogadores) {
    	            turnoAtual = 1;
    	        }

    	        lbTurno.setText("Vez do Jogador: " + turnoAtual);
    	        switch (turnoAtual) {
    	            case 1: btTurnoImg.setIcon(new ImageIcon(getClass().getResource("/Package/Caracol.png"))); break;
    	            case 2: btTurnoImg.setIcon(new ImageIcon(getClass().getResource("/Package/Enguia.png"))); break;
    	            case 3: btTurnoImg.setIcon(new ImageIcon(getClass().getResource("/Package/Peixe.png"))); break;
    	            case 4: btTurnoImg.setIcon(new ImageIcon(getClass().getResource("/Package/Urso.png"))); break;
    	        }

    	        if (posicaoP1 >= 15 || posicaoP2 >= 15 || posicaoP3 >= 15 || posicaoP4 >= 15) {
    	            mostrarRankingFinal(qtdJogadores);
    	        }
    	    }
    	});


      
      add(btDado);
      
      //btInicio = new JButton("ínicio");
      //btInicio.setBounds(97, 35, 110, 110);
      //btInicio.setForeground(Color.black);
      //btInicio.setBackground(Color.getHSBColor(0.55f, 0.2f, 1.0f));
      //add(btInicio);
      
      
      btMostrador = new JLabel(Mostrador);
      btMostrador.setBounds(200, -3, 185, 60);
      btMostrador.setToolTipText("Indicador do jogador do turno");
	add(btMostrador); 

    
      btTurnoImg = new JButton("");
      btTurnoImg.setBounds(330, 1, 50, 50);
      btTurnoImg.setIcon(caracol);
      btTurnoImg.setBorderPainted(false);
		btTurnoImg.setContentAreaFilled(false);
		btTurnoImg.setFocusPainted(false);
		btTurnoImg.setOpaque(false);
      add(btTurnoImg);
      
      
      JButton btnFechar = new JButton("Voltar");
      btnFechar.setFont(new Font("Arial", Font.BOLD, 16));
      btnFechar.setToolTipText("Fechar jogo atual");
      btnFechar.addActionListener(new ActionListener() {
		
    	  @Override
  		public void actionPerformed(ActionEvent e) {
  			// TODO Auto-generated method stub
  				int resposta = JOptionPane.showConfirmDialog(null, "Tem certeza que deseja voltar para a tela de selecionar de personagens??", "Confirma  o", JOptionPane.YES_NO_OPTION);
  			
  				if (resposta == JOptionPane.YES_OPTION) {
  					EntrarJG selecao = new EntrarJG();
  					selecao.setVisible(true);
  					 dispose();
		}
			
			
		}
	});    
      btnFechar.setBounds(0, 0, 100, 75);
      add(btnFechar);
      
      lbImgInicio = new JLabel(new ImageIcon(getClass().getResource("/Package/InicioTabuleiro.png")));
      lbImgInicio.setBounds(0, 120, 250, 250);
      lbImgInicio.setToolTipText("Aqui é aonde começa");
      add(lbImgInicio);
      
      lbN1=new JLabel("1");
      lbN1.setBounds(185, 190, 110, 110);
      lbN1.setForeground(Color.white);
      lbN1.setBackground(new Color(151, 224, 209));
      lbN1.setOpaque(true);
      lbN1.setHorizontalAlignment(SwingConstants.RIGHT);
      lbN1.setVerticalAlignment(SwingConstants.TOP);
      lbN1.setBorder(BorderFactory.createLineBorder(Color.WHITE, 3));
      lbN1.setToolTipText("<html>Ao cair nessa casa “Bolha”, você receberá:<br>"
              + "uma mensagem de informações sobre o animal do nível trófico <br>"
              + "de acordo com a casa que ele está, ou uma curiosidade <br>"
              + "do mesmo.</html>");
      add(lbN1);

      lbN2=new JLabel("2");
      lbN2.setBounds(294, 190, 110, 110);
      lbN2.setForeground(Color.white);
      lbN2.setBackground(new Color(151, 224, 209));
      lbN2.setOpaque(true);
      lbN2.setHorizontalAlignment(SwingConstants.RIGHT);
      lbN2.setVerticalAlignment(SwingConstants.TOP);
      lbN2.setBorder(BorderFactory.createLineBorder(Color.WHITE, 3));
      lbN2.setToolTipText("<html>" 
        		+ "Ao cair nessa casa “Estrela”, você terá que responder uma pergunta,<br>" 
        		+ "selecionando a opção que deseja, mostrando o resultado automaticamente (errado ou<br>" 
        		+ "certo). Se acertou, permanece na casa, se errou, voltará uma casa"
                + "</html>");
      add(lbN2);
      
      lbN3=new JLabel("3");
      lbN3.setBounds(403, 190, 110, 110);
      lbN3.setForeground(Color.white);
      lbN3.setBackground(new Color(151, 224, 209));
      lbN3.setOpaque(true);
      lbN3.setHorizontalAlignment(SwingConstants.RIGHT);
      lbN3.setVerticalAlignment(SwingConstants.TOP);
      lbN3.setBorder(BorderFactory.createLineBorder(Color.WHITE, 3));
      lbN3.setToolTipText("<html>Ao cair nessa casa “Bolha”, você receberá:<br>"
              + "uma mensagem de informações sobre o animal do nível trófico <br>"
              + "de acordo com a casa que ele está, ou uma curiosidade <br>"
              + "do mesmo.</html>");
      add(lbN3);
      
     
      lbN4=new JLabel("4");
      lbN4.setBounds(403, 299, 110, 110);
      lbN4.setForeground(Color.white);
      lbN4.setBackground(new Color(110, 200, 241));
      lbN4.setOpaque(true);
      lbN4.setHorizontalAlignment(SwingConstants.RIGHT);
      lbN4.setVerticalAlignment(SwingConstants.TOP);
      lbN4.setBorder(BorderFactory.createLineBorder(Color.WHITE, 3));
      lbN4.setToolTipText("<html>Ao cair nessa casa “Bolha”, você receberá:<br>"
              + "uma mensagem de informações sobre o animal do nível trófico <br>"
              + "de acordo com a casa que ele está, ou uma curiosidade <br>"
              + "do mesmo.</html>");
      add(lbN4);
      
      lbN5=new JLabel("5");
      lbN5.setBounds(403, 408, 110, 110);
      lbN5.setForeground(Color.white);
      lbN5.setBackground(new Color(110, 200, 241));
      lbN5.setOpaque(true);
      lbN5.setHorizontalAlignment(SwingConstants.RIGHT);
      lbN5.setVerticalAlignment(SwingConstants.TOP);
      lbN5.setBorder(BorderFactory.createLineBorder(Color.WHITE, 3));
      lbN5.setToolTipText("<html>Ao cair nessa casa “Bolha”, você receberá:<br>"
              + "uma mensagem de informações sobre o animal do nível trófico <br>"
              + "de acordo com a casa que ele está, ou uma curiosidade <br>"
              + "do mesmo.</html>");
      add(lbN5);
      
      lbN6=new JLabel("6");
      lbN6.setBounds(512, 408, 110, 110);
      lbN6.setForeground(Color.white);
      lbN6.setBackground(new Color(110, 200, 241));
      lbN6.setOpaque(true);
      lbN6.setHorizontalAlignment(SwingConstants.RIGHT);
      lbN6.setVerticalAlignment(SwingConstants.TOP);
      lbN6.setBorder(BorderFactory.createLineBorder(Color.WHITE, 3));
      lbN6.setToolTipText("<html>" 
      		+ "Ao cair nessa casa “Estrela”, você terá que responder uma pergunta,<br>" 
      		+ "selecionando a opção que deseja, mostrando o resultado automaticamente (errado ou<br>" 
      		+ "certo). Se acertou, permanece na casa, se errou, voltará uma casa"
              + "</html>");
      add(lbN6);
      
     
     
      
      lbN7=new JLabel("7");
      lbN7.setBounds(621, 408, 110, 110);
      lbN7.setForeground(Color.white);
      lbN7.setBackground(new Color(16, 123, 156));
      lbN7.setOpaque(true);
      lbN7.setHorizontalAlignment(SwingConstants.RIGHT);
      lbN7.setVerticalAlignment(SwingConstants.TOP);
      lbN7.setBorder(BorderFactory.createLineBorder(Color.WHITE, 3));
      lbN7.setToolTipText("<html>Ao cair nessa casa “Bolha”, você receberá:<br>"
              + "uma mensagem de informações sobre o animal do nível trófico <br>"
              + "de acordo com a casa que ele está, ou uma curiosidade <br>"
              + "do mesmo.</html>");
      add(lbN7);
      
      lbN8=new JLabel("8");
      lbN8.setBounds(621, 299, 110, 110);
      lbN8.setForeground(Color.white);
      lbN8.setBackground(new Color(16, 123, 156));
      lbN8.setOpaque(true);
      lbN8.setHorizontalAlignment(SwingConstants.RIGHT);
      lbN8.setVerticalAlignment(SwingConstants.TOP);
      lbN8.setBorder(BorderFactory.createLineBorder(Color.WHITE, 3));
      lbN8.setToolTipText("<html>Ao cair nessa casa “Bolha”, você receberá:<br>"
              + "uma mensagem de informações sobre o animal do nível trófico <br>"
              + "de acordo com a casa que ele está, ou uma curiosidade <br>"
              + "do mesmo.</html>");
      add(lbN8);
      
      lbN9=new JLabel("9");
      lbN9.setBounds(621, 190, 110, 110);
      lbN9.setForeground(Color.white);
      lbN9.setBackground(new Color(16, 123, 156));
      lbN9.setOpaque(true);
      lbN9.setHorizontalAlignment(SwingConstants.RIGHT);
      lbN9.setVerticalAlignment(SwingConstants.TOP);
      lbN9.setBorder(BorderFactory.createLineBorder(Color.WHITE, 3));
      lbN9.setToolTipText("<html>" 
      		+ "Ao cair nessa casa “Estrela”, você terá que responder uma pergunta,<br>" 
      		+ "selecionando a opção que deseja, mostrando o resultado automaticamente (errado ou<br>" 
      		+ "certo). Se acertou, permanece na casa, se errou, voltará uma casa"
              + "</html>");
      add(lbN9);
      
     
      
      lbN10=new JLabel("10");
      lbN10.setBounds(730, 190, 110, 110);
      lbN10.setForeground(Color.white);
      lbN10.setBackground(new Color(149, 214, 216));
      lbN10.setOpaque(true);
      lbN10.setHorizontalAlignment(SwingConstants.RIGHT);
      lbN10.setVerticalAlignment(SwingConstants.TOP);
      lbN10.setBorder(BorderFactory.createLineBorder(Color.WHITE, 3));
      lbN10.setToolTipText("<html>Ao cair nessa casa “Bolha”, você receberá:<br>"
              + "uma mensagem de informações sobre o animal do nível trófico <br>"
              + "de acordo com a casa que ele está, ou uma curiosidade <br>"
              + "do mesmo.</html>");
      add(lbN10);

      lbN11=new JLabel("11");
      lbN11.setBounds(839, 190, 110, 110);
      lbN11.setForeground(Color.white);
      lbN11.setBackground(new Color(149, 214, 216));
      lbN11.setOpaque(true);
      lbN11.setHorizontalAlignment(SwingConstants.RIGHT);
      lbN11.setVerticalAlignment(SwingConstants.TOP);
      lbN11.setBorder(BorderFactory.createLineBorder(Color.WHITE, 3));
      lbN11.setToolTipText("<html>Ao cair nessa casa “Bolha”, você receberá:<br>"
              + "uma mensagem de informações sobre o animal do nível trófico <br>"
              + "de acordo com a casa que ele está, ou uma curiosidade <br>"
              + "do mesmo.</html>");
      add(lbN11);
      
      lbN12=new JLabel("12");
      lbN12.setBounds(839, 299, 110, 110);
      lbN12.setForeground(Color.white);
      lbN12.setBackground(new Color(149, 214, 216));
      lbN12.setOpaque(true);
      lbN12.setHorizontalAlignment(SwingConstants.RIGHT);
      lbN12.setVerticalAlignment(SwingConstants.TOP);
      lbN12.setBorder(BorderFactory.createLineBorder(Color.WHITE, 3));
      lbN12.setToolTipText("<html>" 
      		+ "Ao cair nessa casa “Estrela”, você terá que responder uma pergunta,<br>" 
      		+ "selecionando a opção que deseja, mostrando o resultado automaticamente (errado ou<br>" 
      		+ "certo). Se acertou, permanece na casa, se errou, voltará uma casa"
              + "</html>");
      add(lbN12);
      
  
      
      lbN13= new JLabel("13");
      lbN13.setBounds(839, 408, 110, 110);
      lbN13.setForeground(Color.white);
      lbN13.setBackground(new Color(75, 168, 240));
      lbN13.setOpaque(true);
      lbN13.setHorizontalAlignment(SwingConstants.RIGHT);
      lbN13.setVerticalAlignment(SwingConstants.TOP);
      lbN13.setBorder(BorderFactory.createLineBorder(Color.WHITE, 3));
      lbN13.setToolTipText("<html>Ao cair nessa casa “Bolha”, você receberá:<br>"
              + "uma mensagem de informações sobre o animal do nível trófico <br>"
              + "de acordo com a casa que ele está, ou uma curiosidade <br>"
              + "do mesmo.</html>");
      add(lbN13);
      
      lbN14=new JLabel("14");
      lbN14.setBounds(948, 408, 110, 110);
      lbN14.setForeground(Color.white);
      lbN14.setBackground(new Color(75, 168, 240));
      lbN14.setOpaque(true);
      lbN14.setHorizontalAlignment(SwingConstants.RIGHT);
      lbN14.setVerticalAlignment(SwingConstants.TOP);
      lbN14.setBorder(BorderFactory.createLineBorder(Color.WHITE, 3));
      lbN14.setToolTipText("<html>" 
      		+ "Ao cair nessa casa “Estrela”, você terá que responder uma pergunta,<br>" 
      		+ "selecionando a opção que deseja, mostrando o resultado automaticamente (errado ou<br>" 
      		+ "certo). Se acertou, permanece na casa, se errou, voltará uma casa"
              + "</html>");
      add(lbN14);
      
      lbN15=new JLabel("15");
      lbN15.setBounds(1057, 408, 110, 110);
      lbN15.setForeground(Color.white);
      lbN15.setBackground(new Color(75, 168, 240));
      lbN15.setOpaque(true);
      lbN15.setHorizontalAlignment(SwingConstants.RIGHT);
      lbN15.setVerticalAlignment(SwingConstants.TOP);
      lbN15.setBorder(BorderFactory.createLineBorder(Color.WHITE, 3));
      lbN15.setToolTipText("<html>" 
      		+ "Ao cair nessa casa “Estrela”, você terá que responder uma pergunta,<br>" 
      		+ "selecionando a opção que deseja, mostrando o resultado automaticamente (errado ou<br>" 
      		+ "certo). Se acertou, permanece na casa, se errou, voltará uma casa"
              + "</html>");
      add(lbN15);

      
      lbImgFim = new JLabel(new ImageIcon(getClass().getResource("/Package/FinalTabuleiro.png")));
      lbImgFim.setBounds(1098, 338, 250, 250);
      add(lbImgFim);
      
      lbImgEstrela1 = new JLabel(new ImageIcon(getClass().getResource("/Package/Estrela.png")));
      lbImgEstrela1.setBounds(325, 120, 50, 250);
      add(lbImgEstrela1);
      
      lbImgEstrela2 = new JLabel(new ImageIcon(getClass().getResource("/Package/Estrela.png")));
      lbImgEstrela2.setBounds(443, 338, 250, 250);
      add(lbImgEstrela2);
      
      lbImgEstrela3 = new JLabel(new ImageIcon(getClass().getResource("/Package/Estrela.png")));
      lbImgEstrela3.setBounds(552, 120, 250, 250);
      add(lbImgEstrela3);
      
      lbImgEstrela4 = new JLabel(new ImageIcon(getClass().getResource("/Package/Estrela.png")));
      lbImgEstrela4.setBounds(770, 228, 250, 250);
      add(lbImgEstrela4);
      
      lbImgEstrela5 = new JLabel(new ImageIcon(getClass().getResource("/Package/Estrela.png")));
      lbImgEstrela5.setBounds(880, 338, 250, 250);
      add(lbImgEstrela5);
      
      lbImgEstrela6 = new JLabel(new ImageIcon(getClass().getResource("/Package/Estrela.png")));
      lbImgEstrela6.setBounds(990, 338, 250, 250);
      add(lbImgEstrela6);
      
     
      
      lbImgSeta1 = new JLabel(new ImageIcon(getClass().getResource("/Package/Bolha.png")));
      lbImgSeta1.setBounds(335, 122, 250, 250);
      add(lbImgSeta1);
      
      lbImgSeta2 = new JLabel(new ImageIcon(getClass().getResource("/Package/Bolha.png")));
      lbImgSeta2.setBounds(553, 340, 250, 250);
      add(lbImgSeta2);
    
    
      
      lbImgBolha1 = new JLabel(new ImageIcon(getClass().getResource("/Package/Bolha.png")));
      lbImgBolha1.setBounds(118, 120, 250, 250);
      add(lbImgBolha1);
     
      lbImgBolha2 = new JLabel(new ImageIcon(getClass().getResource("/Package/Bolha.png")));
      lbImgBolha2.setBounds(335, 230, 250, 250);
      add(lbImgBolha2);
      
      lbImgBolha3 = new JLabel(new ImageIcon(getClass().getResource("/Package/Bolha.png")));
      lbImgBolha3.setBounds(553, 230, 250, 250);
      add(lbImgBolha3);
      
      lbImgBolha4 = new JLabel(new ImageIcon(getClass().getResource("/Package/Bolha.png")));
      lbImgBolha4.setBounds(770, 120, 250, 250);
      add(lbImgBolha4);
      
      lbImgBolha5 = new JLabel(new ImageIcon(getClass().getResource("/Package/Bolha.png")));
      lbImgBolha5.setBounds(770, 338, 250, 250);
      add(lbImgBolha5);
      
     
     
      lbImgCaveira1 = new JLabel(new ImageIcon(getClass().getResource("/Package/Bolha.png")));
      lbImgCaveira1.setBounds(335, 340, 250, 250);
      add(lbImgCaveira1);
      
      lbImgCaveira2 = new JLabel(new ImageIcon(getClass().getResource("/Package/Bolha.png")));
      lbImgCaveira2.setBounds(660, 120, 250, 250);
      add(lbImgCaveira2);
      
      
      posicaoPersonagem1 = 0;
      posicaoPersonagem2 = 0;
      posicaoPersonagem3 = 0;
      posicaoPersonagem4 = 0;
      
      
      p1 = new JLabel(new ImageIcon(getClass().getResource("/Package/Caracol.png")));
      p1.setBounds(135, 248, 50, 50);
      add(p1);                                                                                                     
      
      
      p2 = new JLabel(new ImageIcon(getClass().getResource("/Package/Enguia.png")));
      p2.setBounds(135, 188, 50, 50);		
      add(p2);
      
      p3 = new JLabel(new ImageIcon(getClass().getResource("/Package/Peixe.png")));
      p3.setBounds(85, 248, 50, 50);		
      add(p3);
      
      p4 = new JLabel(new ImageIcon(getClass().getResource("/Package/Urso.png")));
      p4.setBounds(85, 188, 50, 50);		
      add(p4);
      
      mostrarJogadores(qtdJogadores);
      
      
      lbTurno = new JLabel("Vez do Jogador: 1");
      lbTurno.setForeground(Color.BLACK);
      lbTurno.setFont(new Font("Comic Sans MS", Font.BOLD, 13));
      lbTurno.setBounds(210, 10, 300, 30); 
      add(lbTurno);

	getContentPane().setComponentZOrder(background, getContentPane().getComponentCount() - 1);


      getContentPane().setComponentZOrder(p1, 0);
      getContentPane().setComponentZOrder(p2, 0);
      getContentPane().setComponentZOrder(p3, 0);
      getContentPane().setComponentZOrder(p4, 0);
      getContentPane().setComponentZOrder(lbImgEstrela1, 0);
      getContentPane().setComponentZOrder(lbImgEstrela2, 0);
      getContentPane().setComponentZOrder(lbImgEstrela3, 0);
      getContentPane().setComponentZOrder(lbImgEstrela4, 0);
      getContentPane().setComponentZOrder(lbImgEstrela5, 0);
      getContentPane().setComponentZOrder(lbImgEstrela6, 0);
      getContentPane().setComponentZOrder(lbImgCaveira1, 0);
      getContentPane().setComponentZOrder(lbImgCaveira2, 0);
      getContentPane().setComponentZOrder(lbImgSeta1, 0);
      getContentPane().setComponentZOrder(lbImgSeta2, 0);
      getContentPane().setComponentZOrder(lbImgBolha1, 0);
      getContentPane().setComponentZOrder(lbImgBolha2, 0);
      getContentPane().setComponentZOrder(lbImgBolha3, 0);
      getContentPane().setComponentZOrder(lbImgBolha4, 0);
      getContentPane().setComponentZOrder(lbImgBolha5, 0);
      getContentPane().setComponentZOrder(btTurnoImg, 0);
      getContentPane().setComponentZOrder(lbTurno, 0);
      
        setVisible(true);
    }
	
	   private void mostrarJogadores(int qtd) {
	        p1.setVisible(qtd >= 1);
	        p2.setVisible(qtd >= 2);
	        p3.setVisible(qtd >= 3);
	        p4.setVisible(qtd >= 4);
	    }
     


	// ===== JOGADOR 1 =====
	   private int moverJogador1(JLabel p1, int posicaoAtual, int resultado, String nomeJogador1) {
	       int novaPosicao = posicaoAtual + resultado;
	       if (novaPosicao > 15);

	       int[][] posicoes = {
	           {135, 248}, {183, 190}, {293, 190}, {403, 190}, {403, 300}, {403, 408},
	           {511, 408}, {621, 408}, {621, 300}, {621, 190}, {730, 190}, {838, 190},
	           {840, 300}, {839, 408}, {948, 408}, {1057, 408}
	       };

	       final int[] posAtual = {posicaoAtual};
	       Timer timer = new Timer(700, null);
	       timer.addActionListener(new ActionListener() {
	           @Override
	           public void actionPerformed(ActionEvent e) {
	               if (posAtual[0] < novaPosicao) {
	                   posAtual[0]++;
	                   int[] coords = posicoes[posAtual[0]];
	                   p1.setBounds(coords[0], coords[1], 50, 50);
	               } else {
	                   timer.stop();
	                   acaoCasaJogador1(posAtual[0], p1);
	               }
	           }
	       });
	       timer.start();
	       return novaPosicao;
	   }

	   private void acaoCasaJogador1(int posicao, JLabel p1) {
	       switch (posicao) {
	       case 1:
        	   new Info1().setVisible(true);
        	   break;
        	   
           case 2: 
        	   new Pergunta1(this).setVisible(true);
        	   break;
        	   
           case 3:
        	   new Info2().setVisible(true);
        	   break;
           case 4:
        	   new Info3().setVisible(true);
        	   break;
        	   
           case 5:
        	   new Info8().setVisible(true);
        	   break;
           case 6: 
        	   new Pergunta2(this).setVisible(true);
        	   break;
           case 7:
        	   new Info4().setVisible(true);
        	   break;
           case 8:
        	   new Info5().setVisible(true);
        	   break;
           case 9 :
        	   new Pergunta3(this).setVisible(true);
        	   break;
           case 10:
        	   new Info9().setVisible(true);
        	   break;
           case 11:
        	   new Info6().setVisible(true);
        	   break;
           case 12:
        	   new Pergunta4(this).setVisible(true);
        	   break;
           case 13:
        	   new Info7().setVisible(true);
        	   break;
           case 14:
        	   new Pergunta5(this).setVisible(true);
        	   break;
           case 15: {
           
               new AplicacaoTabuleiro().jogadorZerou("Jogador 1", 15);
               break;
           }
	       }
	   }

	   // ===== JOGADOR 2 =====
	   private int moverJogador2(JLabel p2, int posicaoAtual, int resultado, String nomeJogador2) {
	       int novaPosicao = posicaoAtual + resultado;
	       if (novaPosicao > 15);

	       int[][] posicoes = {
	           {135, 298}, {183, 240}, {293, 240}, {403, 240}, {403, 350}, {403, 458},
	           {511, 458}, {621, 458}, {621, 350}, {621, 240}, {730, 240}, {838, 240},
	           {840, 350}, {839, 458}, {948, 458}, {1057, 458}
	       };

	       final int[] posAtual = {posicaoAtual};
	       Timer timer = new Timer(700, null);
	       timer.addActionListener(new ActionListener() {
	           @Override
	           public void actionPerformed(ActionEvent e) {
	               if (posAtual[0] < novaPosicao) {
	                   posAtual[0]++;
	                   int[] coords = posicoes[posAtual[0]];
	                   p2.setBounds(coords[0], coords[1], 50, 50);
	               } else {
	                   timer.stop();
	                   acaoCasaJogador2(posAtual[0], p2);
	               }
	           }
	       });
	       timer.start();
	       return novaPosicao;
	   }

	   private void acaoCasaJogador2(int posicao, JLabel p2) {
	       switch (posicao) {
	           case 1:
	        	   new Info1().setVisible(true);
	        	   break;
	        	   
	           case 2: 
	        	   new Pergunta1p2(this).setVisible(true);
	        	   break;
	        	   
	           case 3:
	        	   new Info2().setVisible(true);
	        	   break;
	           case 4:
	        	   new Info3().setVisible(true);
	        	   break;
	        	   
	           case 5:
	        	   new Info8().setVisible(true);
	        	   break;
	           case 6: 
	        	   new Pergunta2p2(this).setVisible(true);
	        	   break;
	           case 7:
	        	   new Info4().setVisible(true);
	        	   break;
	           case 8:
	        	   new Info5().setVisible(true);
	        	   break;
	           case 9 :
	        	   new Pergunta3p2(this).setVisible(true);
	        	   break;
	           case 10:
	        	   new Info9().setVisible(true);
	        	   break;
	           case 11:
	        	   new Info6().setVisible(true);
	        	   break;
	           case 12:
	        	   new Pergunta4p2(this).setVisible(true);
	        	   break;
	           case 13:
	        	   new Info7().setVisible(true);
	        	   break;
	           case 14:
	        	   new Pergunta5p2(this).setVisible(true);
	        	   break;
	           case 15: {
	               p2.setBounds(1108, 458, 50, 50);
	               new AplicacaoTabuleiro().jogadorZerou("Jogador 2", 15);
	           }
	       }
	   }

	   // ===== JOGADOR 3 =====
	   private int moverJogador3(JLabel p3, int posicaoAtual, int casas, String nomeJogador3) {
	       int novaPosicao = posicaoAtual + casas;
	       if (novaPosicao > 15);

	       int[][] posicoes = {
	           {135, 348}, {183, 290}, {293, 290}, {403, 290}, {403, 400}, {403, 508},
	           {511, 508}, {621, 508}, {621, 400}, {621, 290}, {730, 290}, {838, 290},
	           {840, 400}, {839, 508}, {948, 508}, {1057, 508}
	       };

	       final int[] posAtual = {posicaoAtual};
	       Timer timer = new Timer(300, null);
	       timer.addActionListener(new ActionListener() {
	           @Override
	           public void actionPerformed(ActionEvent e) {
	               if (posAtual[0] < novaPosicao) {
	                   posAtual[0]++;
	                   int[] coords = posicoes[posAtual[0]];
	                   p3.setBounds(coords[0], coords[1], 50, 50);
	               } else {
	                   timer.stop();
	                   acaoCasaJogador3(posAtual[0], p3);
	               }
	           }
	       });
	       timer.start();
	       return novaPosicao;
	   }

	   private void acaoCasaJogador3(int posicao, JLabel p3) {
	       switch (posicao) {
	       case 1:
        	   new Info1().setVisible(true);
        	   break;
        	   
           case 2: 
        	   new Pergunta1p3(this).setVisible(true);
        	   break;
        	   
           case 3:
        	   new Info2().setVisible(true);
        	   break;
           case 4:
        	   new Info3().setVisible(true);
        	   break;
        	   
           case 5:
        	   new Info8().setVisible(true);
        	   break;
           case 6: 
        	   new Pergunta2p3(this).setVisible(true);
        	   break;
           case 7:
        	   new Info4().setVisible(true);
        	   break;
           case 8:
        	   new Info5().setVisible(true);
        	   break;
           case 9 :
        	   new Pergunta3p3(this).setVisible(true);
        	   break;
           case 10:
        	   new Info9().setVisible(true);
        	   break;
           case 11:
        	   new Info6().setVisible(true);
        	   break;
           case 12:
        	   new Pergunta4p3(this).setVisible(true);
        	   break;
           case 13:
        	   new Info7().setVisible(true);
        	   break;
           case 14:
        	   new Pergunta5p3(this).setVisible(true);
        	   break;
           case 15: {
               p2.setBounds(1108, 458, 50, 50);
               new AplicacaoTabuleiro().jogadorZerou("Jogador 3", 15);
           }
	       }
	   }

	   // ===== JOGADOR 4 =====
	   private int moverJogador4(JLabel p4, int posicaoAtual, int casas, String nomeJogador4) {
	       int novaPosicao = posicaoAtual + casas;
	       if (novaPosicao > 15);

	       int[][] posicoes = {
	           {135, 398}, {183, 340}, {293, 340}, {403, 340}, {403, 450}, {403, 558},
	           {511, 558}, {621, 558}, {621, 450}, {621, 340}, {730, 340}, {838, 340},
	           {840, 450}, {839, 558}, {948, 558}, {1057, 558}
	       };

	       final int[] posAtual = {posicaoAtual};
	       Timer timer = new Timer(300, null);
	       timer.addActionListener(new ActionListener() {
	           @Override
	           public void actionPerformed(ActionEvent e) {
	               if (posAtual[0] < novaPosicao) {
	                   posAtual[0]++;
	                   int[] coords = posicoes[posAtual[0]];
	                   p4.setBounds(coords[0], coords[1], 50, 50);
	               } else {
	                   timer.stop();
	                   acaoCasaJogador4(posAtual[0], p4);
	               }
	           }
	       });
	       timer.start();
	       return novaPosicao;
	   }

	   private void acaoCasaJogador4(int posicao, JLabel p4) {
	       switch (posicao) {
	       case 1:
        	   new Info1().setVisible(true);
        	   break;
        	   
           case 2: 
        	   new Pergunta1p4(this).setVisible(true);
        	   break;
        	   
           case 3:
        	   new Info2().setVisible(true);
        	   break;
           case 4:
        	   new Info3().setVisible(true);
        	   break;
        	   
           case 5:
        	   new Info8().setVisible(true);
        	   break;
           case 6: 
        	   new Pergunta2p4(this).setVisible(true);
        	   break;
           case 7:
        	   new Info4().setVisible(true);
        	   break;
           case 8:
        	   new Info5().setVisible(true);
        	   break;
           case 9 :
        	   new Pergunta3p4(this).setVisible(true);
        	   break;
           case 10:
        	   new Info9().setVisible(true);
        	   break;
           case 11:
        	   new Info6().setVisible(true);
        	   break;
           case 12:
        	   new Pergunta4p4(this).setVisible(true);
        	   break;
           case 13:
        	   new Info7().setVisible(true);
        	   break;
           case 14:
        	   new Pergunta5p4(this).setVisible(true);
        	   break;
           case 15: {
               p2.setBounds(1108, 458, 50, 50);
               new AplicacaoTabuleiro().jogadorZerou("Jogador 2", 15);
           }
	       }
	   }
		    
	    

	    private void mostrarRankingFinal(int qtdJogadores) {
	        Ranking ranking = new Ranking();

	        
	        ranking.adicionarJogador("Jogador 1", posicaoP1);
	        if (qtdJogadores >= 2) ranking.adicionarJogador("Jogador 2", posicaoP2);
	        if (qtdJogadores >= 3) ranking.adicionarJogador("Jogador 3", posicaoP3);
	        if (qtdJogadores >= 4) ranking.adicionarJogador("Jogador 4", posicaoP4);

	        ranking.exibirRanking();
	    }

	    
	    public void actionPerformed(ActionEvent e) {
	        // Não está sendo utilizado no momento, mas precisa ser implementado
	    }      
	}

