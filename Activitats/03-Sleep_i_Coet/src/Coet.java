import java.util.Scanner;

public class Coet {
    public static final int NUM_MOTORS = 4;
    public static final int POTENCIA_MIN = 0;
    public static final int POTENCIA_MAX = 10;

    private final Motor[] motors;

    public Coet() {
        motors = new Motor[NUM_MOTORS];
        for (int i = 0; i < NUM_MOTORS; i++) {
            motors[i] = new Motor(i);
        }
    }

    public void passaAPotencia(int p) {
        if (p < POTENCIA_MIN || p > POTENCIA_MAX) {
            throw new IllegalArgumentException("Potència fora de rang (" + POTENCIA_MIN
                                               + "-" + POTENCIA_MAX + "): " + p);
        }
        System.out.println("Passant a potència " + p);
        for (Motor m : motors) {
            m.setPotencia(p);
        }
    }

    public void arranca() {
        for (Motor m : motors) {
            m.start();
        }
    }

    public void espera() throws InterruptedException {
        for (Motor m : motors) {
            m.join();
        }
    }

    public static void main(String[] args) throws InterruptedException {
        Coet coet = new Coet();
        coet.arranca();
        Scanner sc = new Scanner(System.in);
        int potencia = -1;
        while (potencia != 0 && sc.hasNextLine()) {
            String linia = sc.nextLine().trim();
            if (linia.isEmpty()) {
                continue;
            }
            try {
                int p = Integer.parseInt(linia);
                coet.passaAPotencia(p);
                potencia = p;
            } catch (NumberFormatException e) {
                System.out.println("Error: cal introduir un número enter");
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
        if (potencia != 0) {
            coet.passaAPotencia(0);
        }
        coet.espera();
        sc.close();
    }
}
