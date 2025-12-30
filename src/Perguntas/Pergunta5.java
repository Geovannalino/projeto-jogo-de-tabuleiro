
        package Perguntas;

        import javax.swing.*;

        import View.Tabuleiro;

        import java.awt.Color;
        import java.awt.event.ActionEvent;
        import java.awt.event.ActionListener;

        public class Pergunta5 extends JDialog {

            private static final long serialVersionUID = 1L;
            private JLabel lbFundoRegras;

            private JRadioButton rbR1, rbR2, rbR3, rbR4;
            private ButtonGroup bgRespostasQuestao;
        	private Tabuleiro tela;

            // 🔹 Construtor correto
            public Pergunta5(Tabuleiro tela) {
            	super(tela, true);
            	this.tela = tela;

                this.setTitle("Pergunta 2");
                this.setSize(607, 419);
                this.setResizable(false);
                this.setLocationRelativeTo(null);


                this.setTitle("Pergunta 5");
                this.setSize(607, 419);
                this.setResizable(false);
                this.setLocationRelativeTo(null);

                rbR1 = new JRadioButton("");
                rbR1.setBorderPainted(false);
                rbR1.setContentAreaFilled(false);
                rbR1.setFocusPainted(false);
                rbR1.setOpaque(false);
                rbR1.setBounds(45,143,30,30);
                rbR1.setBackground(Color.LIGHT_GRAY);
                add(rbR1);
                
               
                rbR2 = new JRadioButton("");
                rbR2.setBorderPainted(false);
                rbR2.setContentAreaFilled(false);
                rbR2.setFocusPainted(false);
                rbR2.setOpaque(false);
                rbR2.setBounds(45,220,30,30);
                rbR2.setBackground(Color.LIGHT_GRAY);
                add(rbR2);
                
                rbR3 = new JRadioButton("");
                rbR3.setBorderPainted(false);
                rbR3.setContentAreaFilled(false);
                rbR3.setFocusPainted(false);
                rbR3.setOpaque(false);
                rbR3.setBounds(315,143,60,30);
                rbR3.setBackground(Color.LIGHT_GRAY);
                add(rbR3);
                
                rbR4 = new JRadioButton("");
                rbR4.setBorderPainted(false);
                rbR4.setContentAreaFilled(false);
                rbR4.setFocusPainted(false);
                rbR4.setOpaque(false);
                rbR4.setBounds(317,224,30,30);
                rbR4.setBackground(Color.LIGHT_GRAY);
                add(rbR4);
                
             
                
                // Agrupando Questao 5
                bgRespostasQuestao = new ButtonGroup();
                bgRespostasQuestao.add(rbR1);
                bgRespostasQuestao.add(rbR2);
                bgRespostasQuestao.add(rbR3);
                bgRespostasQuestao.add(rbR4);
                
                
                
        	    
        	    
                lbFundoRegras = new JLabel(new ImageIcon(getClass().getResource("/Background/pergunta5.png")));
                lbFundoRegras.setBounds(0, 0, 607, 419);
                add(lbFundoRegras);
          
                
                



                // Botão "Próximo"
                Icon Proximo = new ImageIcon(getClass().getResource("/Package/btProximo2.png"));
                JButton btProximo = new JButton(Proximo);
                btProximo.setBounds(195, 320, 170, 50);
                btProximo.setBorderPainted(false);
                btProximo.setContentAreaFilled(false);
                btProximo.setFocusPainted(false);
                btProximo.setOpaque(false);
                lbFundoRegras.add(btProximo);

                // 🔹 Ação do botão
                btProximo.addActionListener(new ActionListener() {
                    public void actionPerformed(ActionEvent event) {
                        String resp = getOpcaoSelecionada();

                        if (resp.equals("1")) {
                            JOptionPane.showMessageDialog(null, "Errado! Volte uma casa.");
                            tela. p1.setBounds(839, 408, 50, 50);
                            tela.novaPosicao= -1;
                            dispose();
                        } else if (resp.equals("2")) {
                        	 JOptionPane.showMessageDialog(null, "Correto! Permaneça na casa.");
                        	 dispose();
                        } else if (resp.equals("3")) {
                        	 JOptionPane.showMessageDialog(null, "Errado! Volte uma casa.");
                             tela. p1.setBounds(839, 408, 50, 50);
                             tela.novaPosicao= -1;
                             dispose();
                        } else if (resp.equals("4")) {
                        	 JOptionPane.showMessageDialog(null, "Errado! Volte uma casa.");
                             tela. p1.setBounds(839, 408, 50, 50);
                             tela.novaPosicao= -1;
                             dispose();
                        } else {
                            JOptionPane.showMessageDialog(null, "selecione uma opção!");
                        }
 
                    }
                });

            
            }

            // 🔹 Método para pegar qual opção foi selecionada
            private String getOpcaoSelecionada() {
                if (rbR1.isSelected()) return "1";
                else if (rbR2.isSelected()) return "2";
                else if (rbR3.isSelected()) return "3";
                else if (rbR4.isSelected()) return "4";
                else return "0"; // nenhuma selecionada
            }
        }

