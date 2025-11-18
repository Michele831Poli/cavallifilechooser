import java.util.Random;

public class Cavallo extends Thread {
    private final String nome;
    private final int lunghezza;
    private final boolean azzoppato;
    private final double velocita;
    private int posizione = 0;
    private static volatile boolean garaFinita = false;
    private static String vincitore = "";
    private static Cavallo[] cavalli;

    public Cavallo(String nome, int lunghezza, boolean azzoppato, double velocita) {
        this.nome = nome;
        this.lunghezza = lunghezza;
        this.azzoppato = azzoppato;
        this.velocita = velocita;
    }

    @Override
    public void run() {
        Random random = new Random();

        while (!garaFinita && !Thread.currentThread().isInterrupted()) {
            if (azzoppato) {
                System.out.printf("%-10s: %-50s (azzoppato) %d m%n", nome, "", posizione);
                break;
            }


            double variazione = velocita * (0.9 + random.nextDouble() * 0.2);
            posizione += (int) variazione;

            if (posizione > lunghezza)
                posizione = lunghezza;

            int progress = posizione * 50 / lunghezza;
            String barra = "=".repeat(Math.max(0, progress));
            System.out.printf("%-10s: %-50s %d m%n", nome, barra, posizione);
            System.out.println("_____________________________________________________");

            if (posizione >= lunghezza && !garaFinita) {
                garaFinita = true;
                vincitore = nome;
                interrompiAltriCavalli();
                break;
            }

            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                System.out.printf("%-10s si ferma (interrotto).%n", nome);
                break;
            }
        }
    }

    private void interrompiAltriCavalli() {
        if (cavalli != null) {
            for (Cavallo c : cavalli) {
                if (c != this && c.isAlive()) {
                    c.interrupt();
                }
            }
        }
    }

    public static boolean isGaraFinita() {
        return garaFinita;
    }

    public static String getVincitore() {
        return vincitore;
    }

    public static void setCavalli(Cavallo[] cavalliArray) {
        cavalli = cavalliArray;
    }
}

