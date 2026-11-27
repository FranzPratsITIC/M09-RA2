import java.util.Random;

public class Soci extends Thread {
    private Compte compte;
    private final float aportacio = 10f;
    private final int esperaMax = 100;
    private final Random rnd;
    private final int maxAnys = 10;

    public Soci() {
        this.compte = Compte.getInstancia();
        this.rnd = new Random();
    }

    public Compte getCompte() {
        return compte;
    }

    @Override
    public void run() {
    }
}