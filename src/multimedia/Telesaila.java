package multimedia;

public class Telesaila extends EdukiMultimedia implements Reproduzigarri {
    private int denboraldiak;
    private int atalak;
    private boolean emisioan;

    public Telesaila(String izenburua, String zuzendaria, int argitaratzeUrtea, int iraupena, String adinKalifikazioa,
            int denboraldiak, int atalak, boolean emisioan) {
        super(izenburua, zuzendaria, argitaratzeUrtea, iraupena, adinKalifikazioa);
        this.denboraldiak = denboraldiak;
        this.atalak = atalak;
        this.emisioan = emisioan;
    }

    @Override
    public double kostua() {
        double k = 2.99 * denboraldiak;
        if (emisioan) {
            k += 1.50;
        }
        if (atalak > 50) {
            k += 2.00;
        }
        return k;
    }

    @Override
    public String reproduzitu() {
        return "\"" + getIzenburua() + "\" telesaila erreproduzitzen ari da...";
    }

    @Override
    public String toString() {
        return "Telesaila: " + getIzenburua() + " (" + denboraldiak + " denboraldi)";
    }

    @Override
    public void informazioaErakutsi() {
        System.out.println("  TELESAILA - " + getIzenburua());
        super.informazioaErakutsi();
        System.out.println("Denboraldiak: " + denboraldiak);
        System.out.println("Atalak: " + atalak);
        System.out.println("Emisioan: " + (emisioan ? "Bai" : "Ez"));
        System.out.println("Kostua: " + String.format("%.2f", kostua()) + " \u20AC");
    }
}
