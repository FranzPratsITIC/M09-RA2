import java.util.Random;

public class Assistent extends Thread {
    private String nom;
    private Esdeveniment esdeveniment;
    private Random random;

    public Assistent(String nom, Esdeveniment esdeveniment) {
        this.nom = nom;
        this.esdeveniment = esdeveniment;
        this.random = new Random();
    }

    public String getNom() {
        return nom;
    }

    @Override
    public void run() {
        while (true) {
            if (random.nextDouble() < 0.5) {
                esdeveniment.ferReserva(this);
            } else {
                esdeveniment.cancelaReserva(this);
            }

            try {
                Thread.sleep(random.nextInt(1001));
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }
}