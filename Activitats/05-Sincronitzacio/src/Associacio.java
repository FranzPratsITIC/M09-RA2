import java.util.Locale;

public class Associacio {
    private final int numSocis = 1000;
    private Soci[] socis;

    public Associacio() {
        this.socis = new Soci[numSocis];
        for (int i = 0; i < numSocis; i++) {
            socis[i] = new Soci();
        }
    }

    public void iniciaCompteTempsSocis() {
        for (Soci soci : socis) {
            soci.start();
        }
    }

    public void esperaPeriodeSocis() throws InterruptedException {
        for (Soci soci : socis) {
            soci.join();
        }
    }

    public void mostraBalancComptes() {
        System.out.printf(Locale.forLanguageTag("ca-ES"), "Saldo: %.2f%n", Compte.getInstancia().getSaldo());
    }

    public static void main(String[] args) throws InterruptedException {
        Associacio associacio = new Associacio();
        associacio.iniciaCompteTempsSocis();
        associacio.esperaPeriodeSocis();
        associacio.mostraBalancComptes();
    }
}
