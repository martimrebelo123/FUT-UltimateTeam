package fut;

import java.io.Serializable;

public class Jogador implements Serializable {

    private String nome;
    private String posicao;
    private String nacionalidade;
    private String clube;
    private int overall;
    private int velocidade;
    private int remate;
    private int passe;
    private int drible;
    private int defesa;
    private int fisico;
    private String raridade; // "Ouro", "Prata", "Bronze"
    private int preco;

    public Jogador(String nome, String posicao, String nacionalidade, String clube,
                   int velocidade, int remate, int passe, int drible, int defesa, int fisico) {
        this.nome = nome;
        this.posicao = posicao;
        this.nacionalidade = nacionalidade;
        this.clube = clube;
        this.velocidade = velocidade;
        this.remate = remate;
        this.passe = passe;
        this.drible = drible;
        this.defesa = defesa;
        this.fisico = fisico;
        this.overall = calcularOverall();
        this.raridade = calcularRaridade();
        this.preco = calcularPreco();
    }

    private int calcularOverall() {
        return (velocidade + remate + passe + drible + defesa + fisico) / 6;
    }

    private String calcularRaridade() {
        if (overall >= 75) return "Ouro";
        else if (overall >= 60) return "Prata";
        else return "Bronze";
    }

    private int calcularPreco() {
        return overall * 1000 + (int)(Math.random() * 5000);
    }

    // Getters
    public String getNome() { return nome; }
    public String getPosicao() { return posicao; }
    public String getNacionalidade() { return nacionalidade; }
    public String getClube() { return clube; }
    public int getOverall() { return overall; }
    public int getVelocidade() { return velocidade; }
    public int getRemate() { return remate; }
    public int getPasse() { return passe; }
    public int getDrible() { return drible; }
    public int getDefesa() { return defesa; }
    public int getFisico() { return fisico; }
    public String getRaridade() { return raridade; }
    public int getPreco() { return preco; }
    public void setPreco(int preco) { this.preco = preco; }

    @Override
    public String toString() {
        return nome + " (" + posicao + ") - " + overall + " OVR";
    }
}
