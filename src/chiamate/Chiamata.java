package chiamate;

public class Chiamata {
    private double durata;
    private String numeroChiamato;

    // Costruttore
    public Chiamata(double durata, String numeroChiamato) {
        this.durata = durata;
        this.numeroChiamato = numeroChiamato;
    }

    // Getter
    public double getDurata() {
        return durata;
    }

    public String getNumeroChiamato() {
        return numeroChiamato;
    }
}