package multimedia;

public class Filma extends EdukiMultimedia implements Reproduzigarri, Deskargagarri {
    private String kategoria;
    private boolean saria;

    public Filma(String izenburua, String zuzendaria, int argitaratzeUrtea, int iraupena, String adinKalifikazioa,
            String kategoria, boolean saria) {
        super(izenburua, zuzendaria, argitaratzeUrtea, iraupena, adinKalifikazioa);
        this.kategoria = kategoria;
        this.saria = saria;
    }
 // -------------------------------------------------
    // KOSTUA
    @Override
    public double kostua() {
        double k = 3.95;
        if (saria) {
            k += 1.00;
        }
        if (balorazioa() > 4.0) {
            k += 0.50;
        }
        return k;
    }
 // -------------------------------------------------

    @Override
    public String reproduzitu() {
        return "\"" + getIzenburua() + "\" filma erreproduzitzen ari da...";
    }

    @Override
    public String deskargatu() {
        return "Filma deskargatzen: [" + getIzenburua() + "]...";
    }

    @Override
    public String toString() {
        return "Filma: " + getIzenburua() + " (" + kategoria + ")";
    }

    @Override
    public void informazioaErakutsi() {
        System.out.println("  FILMA - " + getIzenburua());
        super.informazioaErakutsi();
        System.out.println("Kategoria: " + kategoria);
        System.out.println("Saria: " + (saria ? "Bai" : "Ez"));
        System.out.println("Kostua: " + String.format("%.2f", kostua()) + " \u20AC");
    }
}
