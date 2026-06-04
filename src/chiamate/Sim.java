package chiamate;

public class Sim {
    private String numeroTelefono;
    private double credito;
    private Chiamata[] listaChiamata;


    public Sim(String numeroTelefono) {
        this.numeroTelefono = numeroTelefono;
        this.credito = 0.0;
        this.listaChiamata = new Chiamata[5];
    }


    public void setListaChiamata(Chiamata[] chiamate) {
        this.listaChiamata = chiamate;
    }


    public void stampaDatiSim() {
        System.out.println("--- DATI CARTA SIM ---");
        System.out.println("Numero: " + this.numeroTelefono);
        System.out.println("Credito: " + this.credito + " Euro");
        System.out.println("Cronologia ultime 5 chiamate:");

        for (int i = 0; i < listaChiamata.length; i++) {
            if (listaChiamata[i] != null) {
                System.out.println("Chiamata " + (i + 1) + " -> Numero: " +
                        listaChiamata[i].getNumeroChiamato() +
                        ", Durata: " + listaChiamata[i].getDurata() + " min");
            } else {
                System.out.println("Chiamata " + (i + 1) + " -> [Nessun dato]");
            }
        }
    }
}