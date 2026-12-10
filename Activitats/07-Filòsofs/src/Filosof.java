import java.util.Random;

public class Filosof extends Thread {
    private Forquilla forquillaEsquerra;
    private Forquilla forquillaDreta;
    private int gana;
    private final Random random = new Random();

    public Filosof(String nom) {
        super(nom);
    }

    public Forquilla getForquillaEsquerra() { return forquillaEsquerra; }
    public void setForquillaEsquerra(Forquilla f) { forquillaEsquerra = f; }
    public Forquilla getForquillaDreta() { return forquillaDreta; }
    public void setForquillaDreta(Forquilla f) { forquillaDreta = f; }

    private void escriu(String missatge) {
        System.out.println("Filòsof: " + getName() + " " + missatge);
    }

    public void menjar() throws InterruptedException {
        // TODO: si no pot menjar, deixar l'esquerra, comptar la gana i reintentar
        if (!forquillaEsquerra.isEnUs()) {
            forquillaEsquerra.setEnUs(true);
            escriu("agafa la forquilla esquerra " + forquillaEsquerra.getNumero());

            if (!forquillaDreta.isEnUs()) {
                forquillaDreta.setEnUs(true);
                escriu("agafa la forquilla dreta " + forquillaDreta.getNumero());
                escriu("menja");
                Thread.sleep(1000 + random.nextInt(1001));
                escriu("ha acabat de menjar");
                forquillaDreta.setEnUs(false);
            }
            forquillaEsquerra.setEnUs(false);
        }
    }

    public void pensar() throws InterruptedException {
        escriu("pensant");
        Thread.sleep(1000 + random.nextInt(1001)); // 1 - 2 s
    }

    @Override
    public void run() {
        try {
            while (true) {
                menjar();
                pensar();
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
