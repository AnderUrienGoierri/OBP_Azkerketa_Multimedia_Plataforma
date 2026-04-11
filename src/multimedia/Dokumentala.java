package multimedia;

public class Dokumentala extends EdukiMultimedia implements Reproduzigarri {
    private String gaia;

    public Dokumentala(String izenburua, String zuzendaria, int argitaratzeUrtea, int iraupena, String adinKalifikazioa,
            String gaia) {
        super(izenburua, zuzendaria, argitaratzeUrtea, iraupena, adinKalifikazioa);
        this.gaia = gaia;
    }

    @Override
    public double kostua() {
        double k = 1.50;
        if (gaia != null && gaia.equalsIgnoreCase("Natura")) {
            k += 0.50;
        }
        return k;
    }

    @Override
    public String reproduzitu() {
        return "\"" + getIzenburua() + "\" dokumentala erreproduzitzen ari da...";
    }

    @Override
    public void informazioaErakutsi() {
        System.out.println("  DOKUMENTALA - " + getIzenburua());
        super.informazioaErakutsi();
        System.out.println("Gaia: " + gaia);
        System.out.println("Kostua: " + String.format("%.2f", kostua()) + " \u20AC");
    }

    @Override
    public String toString() {
        return "Dokumentala: " + getIzenburua() + " (" + gaia + ")";
    }
}
