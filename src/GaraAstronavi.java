import java.util.ArrayList;
import java.util.List;

public class GaraAstronavi {
    public static void main(String[] args) {
        Percorso percorso = new Percorso(500, "Nebula Run");
        Giudice giudice = new Giudice(percorso);

        List<Astronave> partecipanti = new ArrayList<>();
        partecipanti.add(new Astronave("Space pellic expedition", 60, giudice, percorso));
        partecipanti.add(new Astronave("Mentani expo", 50, giudice, percorso));
        partecipanti.add(new Astronave("Gentili overstars", 70, giudice, percorso));

        giudice.avviaGara(partecipanti);

        // Attende che la gara finisca
        while (giudice.isGaraInCorso()) {
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }

        System.out.println("Main: la gara è terminata.");
    }
}
