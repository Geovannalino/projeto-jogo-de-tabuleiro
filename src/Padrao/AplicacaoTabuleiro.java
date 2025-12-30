package Padrao;
import View.Ranking;
import View.Tabuleiro;

public class AplicacaoTabuleiro {
    private Ranking ranking;
    private Tabuleiro tabuleiro;
    private int qtdJogadores;
    
    public AplicacaoTabuleiro() {
        this.ranking = new Ranking();
        this.tabuleiro = new Tabuleiro(qtdJogadores);
    }
    
    public void jogadorZerou(String nomeJogador, int casaFinal) {
        // Adiciona o jogador ao ranking e mostra a tela
        ranking.adicionarJogador(nomeJogador, casaFinal);

    }
}