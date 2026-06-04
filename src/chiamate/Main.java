package chiamate;

public class Main {
    public static void main(String[] args) {
        Sim miaSim = new Sim("3331234567");


        Chiamata[] registro = new Chiamata[5];
        registro[0] = new Chiamata(5.5, "3471122333");
        registro[1] = new Chiamata(12.0, "3284455666");
        registro[2] = new Chiamata(2.3, "3317788999");

        miaSim.setListaChiamata(registro);


        miaSim.stampaDatiSim();
    }
}