package fut;

import java.io.*;

public class GestorFicheiros {

    private static final String FICHEIRO_CLUBE = "clube.dat";
    private static final String FICHEIRO_MERCADO = "mercado.dat";

    public static void guardarClube(Clube clube) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FICHEIRO_CLUBE))) {
            oos.writeObject(clube);
            System.out.println("Clube guardado com sucesso!");
        } catch (IOException e) {
            System.out.println("Erro ao guardar clube: " + e.getMessage());
        }
    }

    public static Clube carregarClube() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FICHEIRO_CLUBE))) {
            return (Clube) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            return null; // Retorna null se não existir ficheiro
        }
    }

    public static void guardarMercado(Mercado mercado) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FICHEIRO_MERCADO))) {
            oos.writeObject(mercado);
        } catch (IOException e) {
            System.out.println("Erro ao guardar mercado: " + e.getMessage());
        }
    }

    public static Mercado carregarMercado() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FICHEIRO_MERCADO))) {
            return (Mercado) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            return new Mercado(); // Mercado novo se não existir
        }
    }

    public static boolean existeFicheiro() {
        File f = new File(FICHEIRO_CLUBE);
        return f.exists();
    }
}
