public class Organitzador {
    private final int placesMaximes = 5;
    private final int numAssistents = 10;
    private final Esdeveniment esdeveniment;
    private final Assistent[] assistents;

    public Organitzador() {
        esdeveniment = new Esdeveniment(placesMaximes);
        assistents = new Assistent[numAssistents];
        for (int i = 0; i < numAssistents; i++) {
            assistents[i] = new Assistent("Assistent-" + i, esdeveniment);
        }
    }

    public void iniciaAssistents() {
        for (Assistent assistent : assistents) {
            assistent.start();
        }
    }

    public static void main(String[] args) {
        Organitzador organitzador = new Organitzador();
        organitzador.iniciaAssistents();
    }
}