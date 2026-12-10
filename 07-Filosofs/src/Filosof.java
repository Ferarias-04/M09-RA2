import java.util.Random;

public class Filosof extends Thread {
    private Forquilla forquillaEsquerra;
    private Forquilla forquillaDreta;
    private int gana;
    private final Random random = new Random();

    public Filosof(String nom) {
        super(nom);
        this.gana = 0;
    }

    public Forquilla getForquillaEsquerra() {
         return forquillaEsquerra; 
    }
    public void setForquillaEsquerra(Forquilla f) {
         this.forquillaEsquerra = f; 
    }
    public Forquilla getForquillaDreta() { 
        return forquillaDreta; 
    }
    public void setForquillaDreta(Forquilla f) {
         this.forquillaDreta = f;
    }
    public int getGana() {
         return gana;
    }

    private void espera(int min, int max) {
        try {
            Thread.sleep(min + random.nextInt(max - min + 1));
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    private void esperaIGana() {
        gana++;
        System.out.println("Filòsof: " + getName() + " gana=" + gana);
        espera(500, 1000);
    }

    public void menjar() {
        while (true) {
            if (forquillaEsquerra.isEnUs()) {          // esquerra ocupada
                esperaIGana();
                continue;
            }
            forquillaEsquerra.setEnUs(true);
            System.out.println("Filòsof: " + getName() + " agafa la forquilla esquerra " + forquillaEsquerra.getNumero());

            if (forquillaDreta.isEnUs()) {             // dreta ocupada: deixa l'esquerra
                forquillaEsquerra.setEnUs(false);
                System.out.println("Filòsof: " + getName() + " deixa l'esquerra(" + forquillaEsquerra.getNumero() + ") i espera (dreta ocupada)");
                esperaIGana();
                continue;
            }
            forquillaDreta.setEnUs(true);
            System.out.println("Filòsof: " + getName() + " agafa la forquilla dreta " + forquillaDreta.getNumero());

            System.out.println("Filòsof: " + getName() + " menja");
            espera(1000, 2000);
            gana = 0;
            System.out.println("Filòsof: " + getName() + " ha acabat de menjar");
            forquillaDreta.setEnUs(false);
            forquillaEsquerra.setEnUs(false);
            return;
        }
    }

    public void pensar() {
        System.out.println("Filòsof: " + getName() + " pensant");
        espera(1000, 2000);
    }

    @Override
    public void run() {
        while (true) {
            menjar();
            pensar();
        }
    }
}