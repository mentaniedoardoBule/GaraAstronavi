import java.util.List;
import java.io.FileWriter;
import java.io.IOException;

public class GestoreFile {
    public void salvaClassifica(List<Astronave> classifica, Percorso percorso) {
        String filename = "classifica_" + percorso.getNomePercorso().replaceAll("\\s+","_") + ".txt";
        try (FileWriter fw = new FileWriter(filename)) {
            fw.write("Classifica finale per il percorso: " + percorso.getNomePercorso() + "\n");
            for (int i = 0; i < classifica.size(); i++) {
                Astronave a = classifica.get(i);
                fw.write((i + 1) + ". " + a.getNome() + " - " + a.getDistanzaPercorsa() + "\n");
            }
            System.out.println("Classifica salvata su: " + filename);
        } catch (IOException e) {
            System.out.println("Errore nel salvataggio della classifica: " + e.getMessage());
        }
    }
}

