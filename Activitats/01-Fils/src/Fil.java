public class Fil extends Thread {

    private static final int VOLTES = 9;
    private static final int FEINA = 1000;

    private final long delay;
    private final String textFinal;
    
    public Fil(String nom, int prioritat, long delay, String textFinal) {
        super(nom);
        setPriority(prioritat);
        this.delay = delay;
        this.textFinal = textFinal;
    }

    @Override
    public void run() {
        for (int i = 1; i <= VOLTES; i++) {

            if (delay > 0) {
                try {
                    Thread.sleep(delay);
                } catch (InterruptedException e) {
                    return;
                }
            } else {
                int comptador = 0;
                while (comptador < FEINA) {
                    comptador++;
                }
            }

            System.out.println(getName() + " " + i);
        }

        System.out.println(textFinal + " " + getName());
    }
}
