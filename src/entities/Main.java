package entities;

public class Main {public static void main(String[] args) {
    Rettangolo rettangolo1 = new Rettangolo(10.5, 20.0);
    Rettangolo rettangolo2 = new Rettangolo(5.0, 15.0);

    System.out.println(" Singolo Rettangolo ");
    stampaRettangolo(rettangolo1);

    System.out.println("\nTest Due Rettangoli ");
    stampaDueRettangoli(rettangolo1, rettangolo2);
}

    public static void stampaRettangolo(Rettangolo ret) {
        System.out.println("Area Rettangolo: " + ret.calcolaArea());
        System.out.println("Perimetro Rettangolo: " + ret.calcolaPerimetro());
    }

    public static void stampaDueRettangoli(Rettangolo r1, Rettangolo r2) {
        System.out.println("Rettangolo 1:");
        stampaRettangolo(r1);

        System.out.println("\nRettangolo 2:");
        stampaRettangolo(r2);

        double sommaAree = r1.calcolaArea() + r2.calcolaArea();
        double sommaPerimetri = r1.calcolaPerimetro() + r2.calcolaPerimetro();

        System.out.println("\n--- Totali ---");
        System.out.println("Somma delle Aree: " + sommaAree);
        System.out.println("Somma dei Perimetri: " + sommaPerimetri);
    }
}
