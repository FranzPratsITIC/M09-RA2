/**
 * Activitat 02: Fils 02.
 * Cada futbolista és un fil que fa NUM_TIRADES tirades
 * i marca amb una probabilitat de PROBABILITAT.
 */
public class Futbolista extends Thread {
    // Constants de l'enunciat
    public static final int NUM_JUGADORS = 11;
    public static final int NUM_TIRADES = 20;
    public static final float PROBABILITAT = 0.5f;

    // Estadístiques del jugador (el nom es guarda al Thread amb super(nom))
    private int ngols;
    private int ntirades;

    public Futbolista(String nom) {
        super(nom);
        this.ngols = 0;
        this.ntirades = 0;
    }

    @Override
    public void run() {
        for (int i = 0; i < NUM_TIRADES; i++) {
            ntirades++;                          // Actualitza les tirades
            if (Math.random() < PROBABILITAT) {  // Marca amb probabilitat 0.5
                ngols++;
            }
        }
    }

    public int getNgols() {
        return ngols;
    }

    public int getNtirades() {
        return ntirades;
    }

    public static void main(String[] args) throws InterruptedException {
        String[] noms = {"Piqué", "Vinicius", "Torres", "Ramos", "Ronaldo", "Lewan",
                         "Belli", "Arnau", "Aspas", "Messi", "MBapé"};
        Futbolista[] jugadors = new Futbolista[NUM_JUGADORS];

        // 1. Es creen tots els fils
        for (int i = 0; i < NUM_JUGADORS; i++) {
            jugadors[i] = new Futbolista(noms[i]);
        }

        // 2. S'inicien tots els fils
        System.out.println("Inici dels xuts ---------------------");
        for (Futbolista f : jugadors) {
            f.start();
        }

        // 3. S'espera a tots els fils a que acabin
        for (Futbolista f : jugadors) {
            f.join();
        }
        System.out.println("Fi dels xuts -----------------------");

        // 4. Es mostren les estadístiques dels xuts
        System.out.println("--- Estadístiques ------");
        for (Futbolista f : jugadors) {
            System.out.printf("%-9s -> %2d gols%n", f.getName(), f.getNgols());
        }
    }
}
