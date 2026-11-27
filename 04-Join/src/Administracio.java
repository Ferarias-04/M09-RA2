public class Administracio {
 private final int num_poblacio_activa = 50;
 private final Treballador[] poblacio_activa = new Treballador[num_poblacio_activa];

public Administracio() {
    for (int i = 0; i < num_poblacio_activa; i++) {
        poblacio_activa[i] = new Treballador("Ciutadà-" + i, 25000f, 20, 65);
    }
}
public static void main(String[] args) {
    Administracio admin = new Administracio();

    for (Treballador t : admin.poblacio_activa) {
        t.start();
    }

    for(Treballador t : admin.poblacio_activa) {
        try {
            t.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
    for (Treballador t : admin.poblacio_activa) {
        System.out.printf("%-12s -> edat: %d / total: %.2f%n", t.getName(), t.getEdat(), t.getCobrat());
    }
}

}
