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
        while (true) {
            if (!forquillaEsquerra.isEnUs()) {
                forquillaEsquerra.setEnUs(true);
                escriu("agafa la forquilla esquerra " + forquillaEsquerra.getNumero());

                if (!forquillaDreta.isEnUs()) {
                    forquillaDreta.setEnUs(true);
                    escriu("agafa la forquilla dreta " + forquillaDreta.getNumero());
                    break;
                }

                forquillaEsquerra.setEnUs(false);
                escriu("deixa l'esquerra(" + forquillaEsquerra.getNumero()
                        + ") i espera (dreta ocupada)");
            }
            Thread.sleep(500 + random.nextInt(501));
            gana++;
            escriu("gana=" + gana);
        }

        escriu("menja");
        Thread.sleep(1000 + random.nextInt(1001));
        escriu("ha acabat de menjar");
        gana = 0;
        forquillaEsquerra.setEnUs(false);
        forquillaDreta.setEnUs(false);
    }

    public void pensar() throws InterruptedException {
        escriu("pensant");
        Thread.sleep(1000 + random.nextInt(1001));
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
