package fut;

import java.io.Serializable;
import java.util.ArrayList;

public class Equipa implements Serializable {

    private String nome;
    private ArrayList<Jogador> titulares;
    private ArrayList<Jogador> suplentes;
    private String formacao;

    public Equipa(String nome) {
        this.nome = nome;
        this.titulares = new ArrayList<>();
        this.suplentes = new ArrayList<>();
        this.formacao = "4-3-3";
    }

    public boolean adicionarTitular(Jogador j) {
        if (titulares.size() < 11) {
            titulares.add(j);
            return true;
        }
        return false;
    }

    public boolean adicionarSuplente(Jogador j) {
        if (suplentes.size() < 7) {
            suplentes.add(j);
            return true;
        }
        return false;
    }

    public void removerJogador(Jogador j) {
        titulares.remove(j);
        suplentes.remove(j);
    }

    public int getOverallEquipa() {
        if (titulares.isEmpty()) return 0;
        int soma = 0;
        for (Jogador j : titulares) soma += j.getOverall();
        return soma / titulares.size();
    }

    public int getQuimica() {
        // Química simples baseada no número de titulares
        return (titulares.size() * 10);
    }

    // Getters e Setters
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public ArrayList<Jogador> getTitulares() { return titulares; }
    public ArrayList<Jogador> getSuplentes() { return suplentes; }
    public String getFormacao() { return formacao; }
    public void setFormacao(String formacao) { this.formacao = formacao; }

    @Override
    public String toString() {
        return nome + " | " + formacao + " | " + getOverallEquipa() + " OVR";
    }
}
