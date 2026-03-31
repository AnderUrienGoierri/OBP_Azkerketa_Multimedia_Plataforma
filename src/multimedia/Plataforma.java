package multimedia;

public class Plataforma {
    private EdukiMultimedia[] edukiak;
    private int edukiKopurua;

    public Plataforma() {
        this.edukiak = new EdukiMultimedia[50];
        this.edukiKopurua = 0;
    }

    public boolean EdukiaGehitu(EdukiMultimedia edukia) {
        if (edukiKopurua < edukiak.length) {
            edukiak[edukiKopurua] = edukia;
            edukiKopurua++;
            return true;
        }
        System.out.println("Errorea: Plataforma beteta dago, ezin da eduki gehiago sartu.");
        return false;
    }

    public EdukiMultimedia EdukiaBilatu(String izenburua) {
        for (int i = 0; i < edukiKopurua; i++) {
            if (edukiak[i].getIzenburua().equalsIgnoreCase(izenburua)) {
                return edukiak[i];
            }
        }
        return null;
    }

    public void EdukiaErakutsi() {
        if (edukiKopurua == 0) {
            System.out.println("Katalogoa hutsik dago.");
            return;
        }
        System.out.println("========== PLATAFORMAKO EDUKIAK ==========");
        for (int i = 0; i < edukiKopurua; i++) {
            edukiak[i].informazioaErakutsi();
            System.out.println("------------------------------------------");
        }
    }

    public EdukiMultimedia balorazioOnena() {
        if (edukiKopurua == 0)
            return null;
        EdukiMultimedia onena = edukiak[0];
        for (int i = 1; i < edukiKopurua; i++) {
            if (edukiak[i].balorazioa() > onena.balorazioa()) {
                onena = edukiak[i];
            }
        }
        return onena;
    }

    public EdukiMultimedia[] AdinerakoEgokiak(int adina) {
        // Lehenik zenbat dauden kalkulatu
        int kont = 0;
        for (int i = 0; i < edukiKopurua; i++) {
            if (edukiak[i].adinerakoEgokia(adina)) {
                kont++;
            }
        }

        EdukiMultimedia[] edukiEgokiak = new EdukiMultimedia[kont];
        int ind = 0;
        for (int i = 0; i < edukiKopurua; i++) {
            if (edukiak[i].adinerakoEgokia(adina)) {
                edukiEgokiak[ind] = edukiak[i];
                ind++;
            }
        }
        return edukiEgokiak;
    }

    public double Irabaziak() {
        double batura = 0;
        for (int i = 0; i < edukiKopurua; i++) {
            batura += edukiak[i].kostua();
        }
        return batura;
    }

}
