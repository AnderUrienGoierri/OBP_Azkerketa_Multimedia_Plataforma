package multimedia;

public abstract class EdukiMultimedia {
    private String izenburua;  // hau bi aldiz errepikatuta nuen copy&paste egiteagatik
    private String zuzendaria;
    private int argitaratzeUrtea;
    private int iraupena;
    private String adinKalifikazioa; // "TP", "+7", "+13", "+16", "+18"
    private int[] balorazioak;     // hau gaizki nuen [] gabe
    private int balorazioKopurua;

    public EdukiMultimedia(String izenburua, String zuzendaria, int argitaratzeUrtea, int iraupena,
            String adinKalifikazioa) {
        this.izenburua = izenburua;
        this.zuzendaria = zuzendaria;
        this.argitaratzeUrtea = argitaratzeUrtea;
        this.iraupena = iraupena;
        this.adinKalifikazioa = adinKalifikazioa;
        this.balorazioak = new int[100];
        this.balorazioKopurua = 0;
    }

    // This method is required by UML implicitly or if the user wants to add ratings
    public void balorazioaGehitu(int puntuak) {
        if (balorazioKopurua < 100 && puntuak >= 1 && puntuak <= 5) {
            balorazioak[balorazioKopurua] = puntuak;
            balorazioKopurua++;
        }
    }

    public double balorazioa() {
        if (balorazioKopurua == 0)
            return 0.0;
        int batura = 0;
        for (int i = 0; i < balorazioKopurua; i++) {
            batura += balorazioak[i];
        }
        return (double) batura / balorazioKopurua;
    }

    public boolean adinerakoEgokia(int adina) {
        if (adinKalifikazioa.equals("TP"))
            return true;
        try {
            int minimoa = Integer.parseInt(adinKalifikazioa.replace("+", ""));
            return adina >= minimoa;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    public void informazioaErakutsi() {
        System.out.println("Izenburua: " + izenburua);
        System.out.println("Zuzendaria: " + zuzendaria);
        System.out.println("Urtea: " + argitaratzeUrtea);
        System.out.println("Iraupena: " + iraupena + " min");
        System.out.println("Adin-kalifikazioa: " + adinKalifikazioa);
        System.out.println("Batezbesteko balorazioa: " + String.format("%.2f", balorazioa()));
    }

    public abstract double kostua();  // klase-ume bakoitzak bere inplementazio propioa du

    public String getIzenburua() {
        return izenburua;
    }

}
