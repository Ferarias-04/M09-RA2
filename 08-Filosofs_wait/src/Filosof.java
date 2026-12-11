import java.util.Random;

public class Filosof extends Thread {
    private final int numComensal;
    private Forquilla forquillaEsquerra;
    private Forquilla forquillaDreta;
    private int gana;
    private final Random rnd = new Random();

    public Filosof(int numComensal) {
        super("Fil" + numComensal);
        this.numComensal = numComensal;
        this.gana = 0;
    }

    public Forquilla getForquillaEsquerra() {
         return forquillaEsquerra; 
    }
    public void setForquillaEsquerra(Forquilla f) {
         forquillaEsquerra = f; 
    }
    public Forquilla getForquillaDreta() {
         return forquillaDreta; 
    }
    public void setForquillaDreta(Forquilla f) {
         forquillaDreta = f;
    }

    private void espera(int min, int max) throws InterruptedException {
        Thread.sleep(min + rnd.nextInt(max - min + 1));
    }

    public void agafarForquillaEsquerra() throws InterruptedException {
        synchronized (forquillaEsquerra) {
            while (forquillaEsquerra.getPropietari() != Forquilla.LLIURE) {
                System.out.println(getName() + " espera forquilla esq en mans de:" + forquillaEsquerra.getPropietari());
                forquillaEsquerra.wait();
            }
            forquillaEsquerra.setPropietari(numComensal);
        }
    }

    public boolean agafarForquillaDreta() {
        synchronized (forquillaDreta) {
            if (forquillaDreta.getPropietari() != Forquilla.LLIURE) return false;
            forquillaDreta.setPropietari(numComensal);
            return true;
        }
    }

    private void deixar(Forquilla f) {
        synchronized (f) {
            f.setPropietari(Forquilla.LLIURE);
            f.notifyAll();
        }
    }

    public void agafarForquilles() throws InterruptedException {
        while (true) {
            System.out.println(getName() + " intenta agafar forquilla esquerra");
            agafarForquillaEsquerra();
            if (agafarForquillaDreta()) break;
            deixar(forquillaEsquerra);   
            gana++;
            espera(500, 1000);
        }
        System.out.println(getName() + " té forquilles esq(" + forquillaEsquerra.getNumero()
                + ") dreta(" + forquillaDreta.getNumero() + ") i gana:" + gana);
    }

    public void dixarForquilles() {
        deixar(forquillaDreta);
        deixar(forquillaEsquerra);
    }

    public void menjar() throws InterruptedException {
        agafarForquilles();
        System.out.println(getName() + " menja");
        espera(1000, 2000);
        gana = 0;
        System.out.println(getName() + " ha acabat de menjar");
        dixarForquilles();
    }

    public void pensar() throws InterruptedException {
        System.out.println(getName() + " pensant");
        espera(1000, 2000);
    }

    @Override
    public void run() {
        try {
            while (true) {
                menjar();
                pensar();
            }
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}