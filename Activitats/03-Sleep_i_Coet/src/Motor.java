import java.util.Random;

public class Motor extends Thread {
    public static final int TEMPS_MIN = 1000;
    public static final int TEMPS_MAX = 2000;

    private static final Random random = new Random();

    private final int id;
    private int actual;
    private int objectiu;
    private boolean fet;

    public Motor(int id) {
        super("Motor " + id);
        this.id = id;
        this.actual = 0;
        this.objectiu = 0;
        this.fet = true;
    }

    public synchronized void setPotencia(int p) {
        this.objectiu = p;
        this.fet = false;
        notifyAll();
    }

    @Override
    public void run() {
        try {
            while (true) {
                synchronized (this) {
                    while (fet) {
                        wait();
                    }
                    if (actual == objectiu) {
                        fet = true;
                        System.out.printf("Motor %d: FerRes Objectiu: %d Actual: %d%n",
                                          id, objectiu, actual);
                        if (objectiu == 0) {
                            return;
                        }
                        continue;
                    }
                }
                Thread.sleep(TEMPS_MIN + random.nextInt(TEMPS_MAX - TEMPS_MIN + 1));
                synchronized (this) {
                    if (actual < objectiu) {
                        actual++;
                        System.out.printf("Motor %d: Incre. Objectiu: %d Actual: %d%n",
                                          id, objectiu, actual);
                    } else if (actual > objectiu) {
                        actual--;
                        System.out.printf("Motor %d: Decre. Objectiu: %d Actual: %d%n",
                                          id, objectiu, actual);
                    }
                }
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
