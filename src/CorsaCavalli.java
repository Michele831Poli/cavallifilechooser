import javax.swing.JFileChooser;
import java.io.FileWriter;
import java.io.IOException;
import java.io.File;
import java.util.Random;
import java.util.Scanner;

public class CorsaCavalli {
    public static void main(String[] args) {

        // ---- FILECHOOSER PER SCEGLIERE IL FILE DOVE SCRIVERE ----
        JFileChooser chooser = new JFileChooser();
        int result = chooser.showSaveDialog(null);

        if (result != JFileChooser.APPROVE_OPTION) {
            System.out.println("Nessun file selezionato. Programma chiuso.");
            return;
        }

        File fileOutput = chooser.getSelectedFile();
        String path = fileOutput.getAbsolutePath();

        System.out.println("File selezionato: " + path);
        // -----------------------------------------------------------


        Scanner input = new Scanner(System.in);
        Random random = new Random();

        String[] nomiCavalli = {"Carmine", "Nunzio", "Renzo", "Fausto", "Ilvano"};

        System.out.print("Inserisci la lunghezza del percorso (in metri): ");
        int lunghezza = input.nextInt();

        System.out.print("Imposta la velocità dei cavalli (in m/s): ");
        double velocita = input.nextDouble();

        int indiceAzzoppato = random.nextInt(nomiCavalli.length);
        System.out.println("\nDurante il riscaldamento, " + nomiCavalli[indiceAzzoppato] +
                " si è azzoppato e non potrà completare la gara!\n");

        Cavallo[] cavalli = new Cavallo[nomiCavalli.length];
        for (int i = 0; i < nomiCavalli.length; i++) {
            boolean azzoppato = (i == indiceAzzoppato);
            cavalli[i] = new Cavallo(nomiCavalli[i], lunghezza, azzoppato, velocita);
        }

        Cavallo.setCavalli(cavalli);

        for (Cavallo c : cavalli) {
            c.start();
        }

        while (!Cavallo.isGaraFinita()) {
            try {
                Thread.sleep(200);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        String vincitore = Cavallo.getVincitore();
        System.out.println("\nLa gara è finita! Vincitore: " + vincitore);

        // ---- SCRITTURA NEL FILE SELEZIONATO ----
        try (FileWriter writer = new FileWriter(path)) {
            writer.write("Vincitore della gara: " + vincitore);
            System.out.println("Risultato salvato nel file!");
        } catch (IOException e) {
            System.out.println("Errore durante la scrittura del file:");
            e.printStackTrace();
        }
        // ----------------------------------------

        input.close();
    }
}
