package fut;

import java.io.Serializable;
import java.util.ArrayList;

public class Clube implements Serializable {

    private String nome;
    private int moedas;
    private ArrayList<Jogador> plantel;
    private Equipa equipaTitular;

    public Clube(String nome) {
        this.nome = nome;
        this.moedas = 50000; // Moedas iniciais
        this.plantel = new ArrayList<>();
        this.equipaTitular = new Equipa(nome);
    }

    public boolean comprarJogador(Jogador j) {
        if (moedas >= j.getPreco()) {
            moedas -= j.getPreco();
            plantel.add(j);
            return true;
        }
        return false;
    }

    public boolean venderJogador(Jogador j) {
        if (plantel.contains(j)) {
            moedas += j.getPreco();
            plantel.remove(j);
            equipaTitular.removerJogador(j);
            return true;
        }
        return false;
    }

    public void adicionarJogadorGratis(Jogador j) {
        plantel.add(j);
    }

    // Getters e Setters
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public int getMoedas() { return moedas; }
    public void setMoedas(int moedas) { this.moedas = moedas; }
    public ArrayList<Jogador> getPlantel() { return plantel; }
    public Equipa getEquipaTitular() { return equipaTitular; }

    @Override
    public String toString() {
        return nome + " | Moedas: " + moedas + " | Jogadores: " + plantel.size();
    }
}
