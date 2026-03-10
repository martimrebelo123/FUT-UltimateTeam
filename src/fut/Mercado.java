package fut;

import java.io.Serializable;
import java.util.ArrayList;

public class Mercado implements Serializable {

    private ArrayList<Jogador> jogadoresDisponiveis;

    public Mercado() {
        this.jogadoresDisponiveis = new ArrayList<>();
        gerarJogadoresIniciais();
    }

    private void gerarJogadoresIniciais() {
        // Jogadores Ouro (famosos)
        jogadoresDisponiveis.add(new Jogador("Mbappé", "AVA", "França", "PSG", 97, 92, 85, 93, 39, 78));
        jogadoresDisponiveis.add(new Jogador("Haaland", "AVA", "Noruega", "Man City", 88, 97, 70, 78, 45, 95));
        jogadoresDisponiveis.add(new Jogador("Vinicius Jr", "EX", "Brasil", "Real Madrid", 95, 83, 80, 94, 35, 70));
        jogadoresDisponiveis.add(new Jogador("Bellingham", "MC", "Inglaterra", "Real Madrid", 85, 87, 89, 88, 80, 85));
        jogadoresDisponiveis.add(new Jogador("Rodri", "MC", "Espanha", "Man City", 72, 65, 90, 82, 88, 85));
        jogadoresDisponiveis.add(new Jogador("Salah", "EX", "Egito", "Liverpool", 90, 88, 82, 88, 45, 75));
        jogadoresDisponiveis.add(new Jogador("De Bruyne", "MC", "Bélgica", "Man City", 78, 80, 97, 87, 64, 78));
        jogadoresDisponiveis.add(new Jogador("Alisson", "GR", "Brasil", "Liverpool", 50, 25, 70, 50, 92, 80));
        jogadoresDisponiveis.add(new Jogador("Rúben Dias", "DEF", "Portugal", "Man City", 68, 45, 72, 65, 90, 88));
        jogadoresDisponiveis.add(new Jogador("Cancelo", "DEF", "Portugal", "Barcelona", 82, 65, 78, 78, 82, 73));
        jogadoresDisponiveis.add(new Jogador("Pepe", "DEF", "Portugal", "Porto", 60, 50, 65, 58, 88, 90));
        jogadoresDisponiveis.add(new Jogador("Bernardo Silva", "MC", "Portugal", "Man City", 80, 75, 88, 90, 65, 72));
        jogadoresDisponiveis.add(new Jogador("Rafael Leão", "EX", "Portugal", "AC Milan", 93, 82, 75, 90, 32, 75));
        jogadoresDisponiveis.add(new Jogador("Cristiano Ronaldo", "AVA", "Portugal", "Al Nassr", 85, 93, 78, 82, 35, 88));

        // Jogadores Prata
        jogadoresDisponiveis.add(new Jogador("Pedro Gonçalves", "MC", "Portugal", "Sporting", 78, 72, 75, 80, 55, 68));
        jogadoresDisponiveis.add(new Jogador("Gyokeres", "AVA", "Suécia", "Sporting", 80, 85, 65, 72, 40, 85));
        jogadoresDisponiveis.add(new Jogador("Galeno", "EX", "Brasil", "Porto", 88, 72, 68, 82, 30, 70));
        jogadoresDisponiveis.add(new Jogador("Evanilson", "AVA", "Brasil", "Porto", 82, 78, 62, 75, 35, 78));

        // Jogadores Bronze
        jogadoresDisponiveis.add(new Jogador("João Simões", "MC", "Portugal", "Vizela", 65, 55, 62, 60, 58, 65));
        jogadoresDisponiveis.add(new Jogador("Carlos Mané", "EX", "Portugal", "Boavista", 70, 60, 58, 68, 35, 62));
    }

    public void adicionarJogador(Jogador j) {
        jogadoresDisponiveis.add(j);
    }

    public void removerJogador(Jogador j) {
        jogadoresDisponiveis.remove(j);
    }

    public ArrayList<Jogador> getJogadoresDisponiveis() {
        return jogadoresDisponiveis;
    }

    public ArrayList<Jogador> filtrarPorPosicao(String posicao) {
        ArrayList<Jogador> resultado = new ArrayList<>();
        for (Jogador j : jogadoresDisponiveis) {
            if (j.getPosicao().equalsIgnoreCase(posicao)) resultado.add(j);
        }
        return resultado;
    }

    public ArrayList<Jogador> filtrarPorRaridade(String raridade) {
        ArrayList<Jogador> resultado = new ArrayList<>();
        for (Jogador j : jogadoresDisponiveis) {
            if (j.getRaridade().equalsIgnoreCase(raridade)) resultado.add(j);
        }
        return resultado;
    }
}
