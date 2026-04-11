package multimedia;

import java.io.PrintStream; 
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {
        System.setOut(new PrintStream(System.out, true, "UTF-8"));
        
        // plataforma bat sortu:
        Plataforma netflix = new Plataforma();
        Scanner sc = new Scanner(System.in);
        int aukera;

        // Hasierako datu batzuk plataforman, hutsik ez hasteko
        Filma peli1 = new Filma("Inception", "Christopher Nolan", 2010, 148, "+13", "Zientzia-fikzioa", true);
        Filma peli2 = new Filma("Toy Story", "John Lasseter", 1995, 81, "TP", "Komedia", true);
        
        peli1.balorazioaGehitu(5);
        peli1.balorazioaGehitu(5);  // balorazio onena Inception
        
        peli2.balorazioaGehitu(1);
        
        Telesaila serie1 = new Telesaila("Breaking Bad", "Vince Gilligan", 2008, 47, "+18", 5, 62, false);
        
        serie1.balorazioaGehitu(4);
        serie1.balorazioaGehitu(4);   
        
        
        // Dokumentala test egiteko
        Dokumentala doc1 = new Dokumentala("Our Planet", "Alastair Fothergill", 2019, 50, "TP", "Natura");
        
        doc1.balorazioaGehitu(2);
        doc1.balorazioaGehitu(3);
        doc1.balorazioaGehitu(3);
        
        // netfix plataforman gehitu eduki multimedia ezberdinak:
        
        netflix.EdukiaGehitu(peli1);
        netflix.EdukiaGehitu(peli2);
        
        netflix.EdukiaGehitu(serie1);
        
        netflix.EdukiaGehitu(doc1);

        do {
            System.out.println("\n========== PLATAFORMA MENU NAGUSIA ==========");
            System.out.println("1. Eduki berria gehitu (tokia badago)");
            System.out.println("2. Edukia bilatu izenburuaren bidez");
            System.out.println("3. Eduki guztia zerrendatu");
            System.out.println("4. Balorazio onena duen edukia lortu");
            System.out.println("5. Diru-sarrerak (irabaziak) kalkulatu");
            System.out.println("6. Adin baterako egokiak diren edukiak iragazi");
            System.out.println("7. Erreproduzitu eduki multimedia bat");
            System.out.println("8. Deskargatu filma bat (Deskargagarria)");
            System.out.println("9. Baloratu eduki bat");
            System.out.println("0. Irten programatik");
            System.out.print("Sartu zure aukera: ");

            aukera = sc.nextInt();
            sc.nextLine(); // Bufferra garbitu

            switch (aukera) {
                case 1:
                    System.out.print("Mota aukeratu (1. Filma / 2. Telesaila / 3. Dokumentala): ");
                    int mota = sc.nextInt();
                    sc.nextLine(); // Bufferra garbitu

                    System.out.print("Izenburua: ");
                    String izenburua = sc.nextLine();
                    System.out.print("Zuzendaria: ");
                    String zuzendaria = sc.nextLine();
                    System.out.print("Argitaratze urtea: ");
                    int urtea = sc.nextInt();
                    System.out.print("Iraupena minutuetan: ");
                    int iraupena = sc.nextInt();
                    sc.nextLine(); // Bufferra garbitu
                    System.out.print("Adin-kalifikazioa (TP, +7, +13, +16, +18): ");
                    String adinaKalif = sc.nextLine();

                    if (mota == 1) {
                        System.out.print("Kategoria: ");
                        String kategoria = sc.nextLine();
                        System.out.print("Sari garrantzitsua irabazi du? (bai/ez): ");
                        String sariaStr = sc.nextLine();
                        boolean saria = sariaStr.equalsIgnoreCase("bai") || sariaStr.equalsIgnoreCase("true")
                                || sariaStr.equalsIgnoreCase("b");

                        Filma f = new Filma(izenburua, zuzendaria, urtea, iraupena, adinaKalif, kategoria, saria);
                        if (netflix.EdukiaGehitu(f)) {
                            System.out.println("OK: Filma plataforman sartu da.");
                        }
                    } else if (mota == 2) {
                        System.out.print("Denboraldi kopurua: ");
                        int denb = sc.nextInt();
                        System.out.print("Atal kopuru totala: ");
                        int atalak = sc.nextInt();
                        sc.nextLine(); // Bufferra garbitu
                        System.out.print("Emisioan jarraitzen du? (bai/ez): ");
                        String emisioanStr = sc.nextLine();
                        boolean emisioan = emisioanStr.equalsIgnoreCase("bai") || emisioanStr.equalsIgnoreCase("true")
                                || emisioanStr.equalsIgnoreCase("b");

                        Telesaila t = new Telesaila(izenburua, zuzendaria, urtea, iraupena, adinaKalif, denb, atalak,
                                emisioan);
                        if (netflix.EdukiaGehitu(t)) {
                            System.out.println("OK: Telesaila plataforman sartu da.");
                        }
                    } else if (mota == 3) {
                        System.out.print("Gaia: ");
                        String gaia = sc.nextLine();
                        Dokumentala d = new Dokumentala(izenburua, zuzendaria, urtea, iraupena, adinaKalif, gaia);
                        if (netflix.EdukiaGehitu(d)) {
                            System.out.println("OK: Dokumentala plataforman sartu da.");
                        }
                    } else {
                        System.out.println("Errorea: Mota okerra sartu duzu.");
                    }
                    break;

                case 2:
                    System.out.print("Sartu bilatu nahi duzun izenburua: ");
                    String izenBilatu = sc.nextLine();
                    EdukiMultimedia aurkitua = netflix.EdukiaBilatu(izenBilatu);
                    if (aurkitua != null) {
                        System.out.println(">> AURKITUTAKO EDUKIA <<");
                        aurkitua.informazioaErakutsi();
                        if (aurkitua instanceof Reproduzigarri) {
                            System.out.println("Erreprodukzioa: " + ((Reproduzigarri) aurkitua).reproduzitu());
                        }
                    } else {
                        System.out.println("Ez da izenburu hori duen edukirik aurkitu.");
                    }
                    break;

                case 3:
                    System.out.println("\n--- Zer zerregndatu nahi duzu? ---");
                    System.out.println("0. Guztiak");
                    System.out.println("1. Filmak");
                    System.out.println("2. Telesailak");
                    System.out.println("3. Dokumentalak");
                    System.out.print("Sartu aukera: ");
                    int motaIragazi = sc.nextInt();
                    netflix.EdukiakMotarenAraberaErakutsi(motaIragazi);
                    break;

                case 4:
                    EdukiMultimedia onena = netflix.balorazioOnena();
                    if (onena != null) {
                        System.out.println(">> BALORAZIO ONENA DUENA:");
                        onena.informazioaErakutsi();
                    } else {
                        System.out.println("Oraindik ez dago edukirik nahikoa baloraziorekin.");
                    }
                    break;

                case 5:
                    System.out.println("Katalogo osoa erreproduzituz lortuko liratekeen irabaziak:");
                    System.out.println(String.format("%.2f", netflix.Irabaziak()) + " €");
                    break;

                case 6:
                    System.out.print("Sartu erabiltzailearen adina: ");
                    int adinIragazi = sc.nextInt();
                    EdukiMultimedia[] egokiak = netflix.AdinerakoEgokiak(adinIragazi);
                    if (egokiak.length > 0) {
                        System.out.println(">> " + adinIragazi + " urtekoentzat egokiak diren edukiak:");
                        for (EdukiMultimedia e : egokiak) {
                            System.out.println("- " + e.getIzenburua());
                        }
                    } else {
                        System.out.println("Ez dago eduki egokirik adin horretarako.");
                    }
                    break;

                case 7:
                    System.out.print("Sartu erreproduzitu nahi duzun edukiaren izenburua: ");
                    String izenErrepro = sc.nextLine();
                    EdukiMultimedia errepro = netflix.EdukiaBilatu(izenErrepro);
                    if (errepro != null && errepro instanceof Reproduzigarri) {
                        System.out.println(((Reproduzigarri) errepro).reproduzitu());
                    } else if (errepro != null) {
                        System.out.println("Eduki hau ezin da erreproduzitu.");
                    } else {
                        System.out.println("Ez da edukirik aurkitu izenburu horrekin.");
                    }
                    break;

                case 8:
                    System.out.print("Sartu deskargatu nahi duzun filmaren izenburua: ");
                    String izenDesk = sc.nextLine();
                    EdukiMultimedia desk = netflix.EdukiaBilatu(izenDesk);
                    if (desk instanceof Deskargagarri) {
                        System.out.println(((Deskargagarri) desk).deskargatu());
                    } else {
                        System.out.println("Eduki hau ez da deskargagarria.");
                    }
                    break;

                case 9:
                    System.out.println("\n--- Zer mota baloratu nahi duzu? ---");
                    System.out.println("1. Filma");
                    System.out.println("2. Telesaila");
                    System.out.println("3. Dokumentala");
                    System.out.print("Sartu aukera: ");
                    int motaBal = sc.nextInt();
                    sc.nextLine(); // Bufferra garbitu

                    // Mota horretako edukiak erakutsi
                    System.out.println("\n--- Eskuragarri dauden edukiak ---");
                    netflix.EdukiakMotarenAraberaErakutsi(motaBal);

                    System.out.print("\nSartu baloratu nahi duzun edukiaren izenburua: ");
                    String izenBal = sc.nextLine();
                    EdukiMultimedia edukiBal = netflix.EdukiaBilatu(izenBal);

                    if (edukiBal != null) {
                        // Mota egiaztatu
                        boolean motaZuzena = false;
                        if (motaBal == 1 && edukiBal instanceof Filma) motaZuzena = true;
                        if (motaBal == 2 && edukiBal instanceof Telesaila) motaZuzena = true;
                        if (motaBal == 3 && edukiBal instanceof Dokumentala) motaZuzena = true;

                        if (motaZuzena) {
                            System.out.print("Sartu zure balorazioa (1-5): ");
                            int puntuak = sc.nextInt();
                            if (puntuak >= 1 && puntuak <= 5) {
                                edukiBal.balorazioaGehitu(puntuak);
                                System.out.println("Balorazioa gordeta! \"" + edukiBal.getIzenburua() + "\" -> " + puntuak + " puntu.");
                                System.out.println("Batezbesteko berria: " + String.format("%.2f", edukiBal.balorazioa()));
                            } else {
                                System.out.println("Errorea: Puntuazioa 1 eta 5 artean izan behar da.");
                            }
                        } else {
                            System.out.println("Errorea: Eduki hori ez da aukeratutako motakoa.");
                        }
                    } else {
                        System.out.println("Ez da edukirik aurkitu izenburu horrekin.");
                    }
                    break;

                case 0:
                    System.out.println("Agur!");
                    break;

                default:
                    System.out.println("Aukera okerra. Mesedez, saiatu berriro.");
            }
        } while (aukera != 0);

        sc.close();
    }
}
