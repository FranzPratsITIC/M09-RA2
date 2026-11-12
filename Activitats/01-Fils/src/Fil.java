public class Fil extends Thread {

    private final int prioritat;

    public Fil(String nom, int prioritat) {
        super(nom);
        this.prioritat = prioritat;
    }

    @Override
    public void run() {
        setPriority(prioritat);
        for (int i = 1; i <= 9; i++) {
            int comptador = 0;
            while (comptador < 1000) {
                comptador++;
            }
            System.out.println(getName() + " " + i);
        }
        System.out.println("Acaba el fil " + getName());
    }
}
