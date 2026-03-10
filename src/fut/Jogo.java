package fut;

import java.util.Random;

public class Jogo {

    private Equipa equipaCasa;
    private Equipa equipaFora;
    private int golosCasa;
    private int golosFora;
    private String relatorio;

    public Jogo(Equipa equipaCasa, Equipa equipaFora) {
        this.equipaCasa = equipaCasa;
        this.equipaFora = equipaFora;
        this.golosCasa = 0;
        this.golosFora = 0;
        this.relatorio = "";
    }

    public void simular() {
        Random rand = new Random();

        int overallCasa = equipaCasa.getOverallEquipa();
        int overallFora = equipaFora.getOverallEquipa();

        // Calcular probabilidade baseada no overall
        int total = overallCasa + overallFora;
        double probCasa = (double) overallCasa / total;

        // Número de golos baseado na qualidade das equipas
        int maxGolos = 5;
        StringBuilder sb = new StringBuilder();
        sb.append("=== RELATÓRIO DO JOGO ===\n\n");
        sb.append(equipaCasa.getNome()).append(" vs ").append(equipaFora.getNome()).append("\n\n");

        // Simular minutos de jogo
        int[] minutos = {12, 23, 34, 45, 56, 67, 78, 89};
        for (int minuto : minutos) {
            double chance = rand.nextDouble();
            if (chance < 0.35) { // Há golo
                if (rand.nextDouble() < probCasa) {
                    golosCasa++;
                    String marcador = getNomeAleatorioCasa();
                    sb.append("⚽ ").append(minuto).append("' - GOL! ").append(marcador)
                      .append(" marca pelo ").append(equipaCasa.getNome()).append("!\n");
                } else {
                    golosFora++;
                    String marcador = getNomeAleatorioFora();
                    sb.append("⚽ ").append(minuto).append("' - GOL! ").append(marcador)
                      .append(" marca pelo ").append(equipaFora.getNome()).append("!\n");
                }
            }
        }

        sb.append("\n=== RESULTADO FINAL ===\n");
        sb.append(equipaCasa.getNome()).append(" ").append(golosCasa)
          .append(" - ").append(golosFora).append(" ").append(equipaFora.getNome()).append("\n\n");

        if (golosCasa > golosFora) {
            sb.append("🏆 VITÓRIA de ").append(equipaCasa.getNome()).append("!");
        } else if (golosFora > golosCasa) {
            sb.append("🏆 VITÓRIA de ").append(equipaFora.getNome()).append("!");
        } else {
            sb.append("🤝 EMPATE!");
        }

        relatorio = sb.toString();
    }

    private String getNomeAleatorioCasa() {
        if (!equipaCasa.getTitulares().isEmpty()) {
            int idx = (int)(Math.random() * equipaCasa.getTitulares().size());
            return equipaCasa.getTitulares().get(idx).getNome();
        }
        return "Jogador";
    }

    private String getNomeAleatorioFora() {
        if (!equipaFora.getTitulares().isEmpty()) {
            int idx = (int)(Math.random() * equipaFora.getTitulares().size());
            return equipaFora.getTitulares().get(idx).getNome();
        }
        return "Jogador";
    }

    // Getters
    public int getGolosCasa() { return golosCasa; }
    public int getGolosFora() { return golosFora; }
    public String getRelatorio() { return relatorio; }
    public Equipa getEquipaCasa() { return equipaCasa; }
    public Equipa getEquipaFora() { return equipaFora; }
}
