public class Astronave implements Runnable {
    private int speed;
    private int punteggio;
    private String nome;
    private int distanzaPercorsa;
    private Percorso percorso;
    private Giudice giudice;

    public Astronave(String nome, int speed, Giudice giudice, Percorso percorso) {
        this.nome = nome;
        this.speed = speed;
        this.giudice = giudice;
        this.percorso = percorso;
        this.distanzaPercorsa = 0;
    }

    @Override
    public void run() {
        System.out.println(nome + " si prepara per la partenza (Velocità: " + speed + "m/s).");

        while (distanzaPercorsa < percorso.getLunghezzaTotale() && giudice != null && giudice.isGaraInCorso()) {
            try {
                Thread.sleep(1000);
                avanza();
                if (giudice != null) {
                    giudice.notificaAvanzamento(this);
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.out.println(nome + " è stata interrotta.");
                break;
            }
        }
    }

    public synchronized void avanza() {
        distanzaPercorsa += speed;
        if (percorso != null && distanzaPercorsa > percorso.getLunghezzaTotale()) {
            distanzaPercorsa = percorso.getLunghezzaTotale();
        }
    }

    public String getNome() {
        return nome;
    }

    public int getDistanzaPercorsa() {
        return distanzaPercorsa;
    }
}
