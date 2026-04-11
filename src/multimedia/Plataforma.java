package multimedia;

public class Plataforma {
    private EdukiMultimedia[] edukiak;  // eduki-multimedia arraya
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

    // Edukiak motaren arabera iragazita erakutsi (instanceof erabiliz)
    public void EdukiakMotarenAraberaErakutsi(int mota) {
        if (edukiKopurua == 0) {
            System.out.println("Katalogoa hutsik dago.");
            return;
        }

        String motaIzena;
        switch (mota) {
            case 1: motaIzena = "FILMAK"; break;
            case 2: motaIzena = "TELESAILAK"; break;
            case 3: motaIzena = "DOKUMENTALAK"; break;
            default: motaIzena = "EDUKI GUZTIAK"; break;
        }

        System.out.println("========== " + motaIzena + " ==========");
        int aurkitutakoak = 0;
        for (int i = 0; i < edukiKopurua; i++) {
            boolean erakutsi = false;
            if (mota == 0) {
                erakutsi = true;
            } else if (mota == 1 && edukiak[i] instanceof Filma) {
                erakutsi = true;
            } else if (mota == 2 && edukiak[i] instanceof Telesaila) {
                erakutsi = true;
            } else if (mota == 3 && edukiak[i] instanceof Dokumentala) {
                erakutsi = true;
            }

            if (erakutsi) {
                edukiak[i].informazioaErakutsi();
                System.out.println("------------------------------------------");
                aurkitutakoak++;
            }
        }

        if (aurkitutakoak == 0) {
            System.out.println("Ez da mota horretako edukirik aurkitu.");
        } else {
            System.out.println("Guztira: " + aurkitutakoak + " eduki.");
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

    // IRABAZIAK metodoa
    public double Irabaziak() {
        double batura = 0;
        for (int i = 0; i < edukiKopurua; i++) {
            batura += edukiak[i].kostua();           // debug egiteko breakpoint jartzen dugu hemen 
        }
        return batura;
    }

}
