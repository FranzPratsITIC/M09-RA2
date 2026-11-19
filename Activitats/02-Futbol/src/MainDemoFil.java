/**
 * Demostra que tots els programes Java s'executen en un fil:
 * el fil "main".
 */
public class MainDemoFil {
    public static void main(String[] args) {
        // Captura el fil actual en execució
        Thread fil = Thread.currentThread();

        System.out.println("MainDemoFil.main:");
        System.out.println("Prioritat -> " + fil.getPriority() + ", Nom -> " + fil.getName());
        System.out.println("toString() -> " + fil);
    }
}
