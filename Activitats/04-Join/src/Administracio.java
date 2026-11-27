import java.util.Locale;

public class Administracio {
    private static final int num_poblacio_activa = 50;
    private Treballador[] poblacio_activa;

    public Administracio() {
        poblacio_activa = new Treballador[num_poblacio_activa];
        for (int i = 0; i < num_poblacio_activa; i++) {
            poblacio_activa[i] = new Treballador("Ciutadà-" + i, 25000, 20, 65);
        }
    }

    public static void main(String[] args) throws InterruptedException {
        Administracio administracio = new Administracio();

        // Inicia tots els fils
        for (Treballador t : administracio.poblacio_activa) {
            t.start();
        }

        // Espera que acabin tots
        for (Treballador t : administracio.poblacio_activa) {
            t.join();
        }

        // Mostra les estadístiques
        Locale local = Locale.forLanguageTag("ca-ES"); // Coma decimal
        for (Treballador t : administracio.poblacio_activa) {
            System.out.printf(local, "%-10s -> edat: %d / total: %.2f%n", t.getName(), t.getEdat(), t.getCobrat());
        }
    }
}
