package modeloa_UML;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Scanner;

import modeloa.BideoJokoa;
import modeloa.Langilea;




public class Plataforma {
	 private static ArrayList<EdukiMultimedia> edukiak = new ArrayList<>();
	 
	
	
	 public Plataforma() {
		 this.edukiak = new ArrayList<>();
	 

	 //========================================================================================
	    // 1. EDUKI BAT GHEHTU edukiak arraylist-ean
	   // public void edukiaGehitu(EdukiMultimedia e) {
	     //   this.edukiak.add(e);
	      //  System.out.println("Edukia ondo gehitu da: " + e.toString());
	   // }
	    
	 //========================================================================================    

	    // 2. EDUKIA BILATU
	   // public EdukiMultimedia edukiaBilatu(String izenburua) {
	  //      for (EdukiMultimedia izenburua1 : edukiak) {
	        //    if (izenburua1.getIzenburua() == izenburua1) {
	     //           return izenburua1;
	  //          }
	      //  }
	      //  return null; 
	   // }

	    // 3. edukia erakutsi pantailan
	    
	    
	    
	
    public static void main(String[] args) {
    	
   Plataforma plataforma = new Plataforma();
       
       
        // Hasierako 6 eduki sortu (3 filma eta 3 telesail Kontua)
      //  edukiak.add(new Filma("Harry Potter","Mikel Landa", 2000, 0 , 8, 1, "magia", true ));
       // edukiak.add(new Filma("El señor de los anillos","Ane Miren", 2001,7,9,1, "fantasia", true));
       // edukiak.add(new Filma("Dos tontos muy tontos","Jon Agirre",1999,18,7,1, "komedia", false ));

       // edukiak.add(new Telesaila(4,"Irati Etxeberria","ES2100004444", "44332211D", 10000.00, 0.05));
       // edukiak.add(new Telesaila(5,"Aitor Zabaleta","ES2100005555", "55667788E", 5600.20, 0.02));
      //  edukiak.add(new Telesaila(6,"Maite Garmendia","ES2100006666", "99887766F", 23000.00, 0.04));
        
        
     

 //========================================================================================
        Scanner sc = new Scanner(System.in);
        int aukera = 0;

        do {
            System.out.println("\n---Multimedia Plataforma kudeaketa ---");
            System.out.println("1. Eduki bat gehitu");
            System.out.println("2. Eduki bat bilatu");
            System.out.println("3. Edukiak pantailan erakuktsi (toSTring)");
            System.out.println("4. Balorazio onena duen edukia erakutsi");
            System.out.println("5. Adina sartu eta egokiak diren edukiak erakutsi");
            System.out.println("6. Irabaziak kalkulatu");
            System.out.println("7. Itxi programa");
            System.out.println();
            System.out.println("Aukeratu bat: ");

            if (!sc.hasNextInt()) {   // egiaztatu int bat dela sartutako aukera
                System.out.println("Mesedez, sartu zenbaki bat.");
                sc.next();
                continue;
            }
            aukera = sc.nextInt();
            sc.nextLine(); // Garbitu introa
 //========================================================================================
            switch (aukera) {
 //========================================================================================
                case 1:  // sortu eduki berri bat
                    System.out.println("Mota: 1) Filma  2) Telesaila");
                    int mota = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Sartu edukiaren izenburua: ");
                    String izenburua = sc.nextLine();
                    
                    System.out.print("Sartu edukiaren zuzendaria: ");
                    String zuzendaria = sc.nextLine();
                  
                    System.out.print("Sartu argitaratze urtea");
                    int argitaratzeUrtea = sc.nextInt();
                    sc.nextLine();
                    
                    System.out.print("Sartu Adin kalifikazioa,adin minimoa (0,7,16,18)");
                    int adinKalifikazioa = sc.nextInt();
                    sc.nextLine();
                    
                    System.out.print("balorazioak)");
                    int balorazioak = sc.nextInt();
                    sc.nextLine();
                    
                    System.out.print("balorazioKopurua:)");
                    int balorazioKopurua = sc.nextInt();
                    sc.nextLine();
                    
                    

                    if (mota == 1) {
                        System.out.print("Sartu kategoria: ");
                        String kategoria = sc.nextLine();
                        edukiak.add(new Filma(izenburua, zuzendaria, argitaratzeUrtea, adinKalifikazioa, balorazioKopurua, kategoria));
                        System.out.println("Kontu Arrunta ongi sortu da!");
                    } else if (mota == 2) {
                        System.out.print("Sartu Interesa (Hamarrenetan, adib: 0.05): ");
                        double interesa = sc.nextDouble();
                        konedukiaktuak.add(new AurrezkiKontua(mota, izena, nan, izena, saldoa, interesa));
                        System.out.println("Aurrezki Kontua ongi sortu da!");
                    } else {
                        System.out.println("Aukera okerra. Ez da konturik sortu.");
                    }
                    break;
                    //========================================================================================
               
 
                case 2: // bilatu edukia izenburuarekin
                    System.out.print("Sartu bilatu nahi duzun konedukiaren Izenburua: ");
                    String izenburuaBilatu = sc.nextLine();
                    boolean aurkituaIzenburua = false;
                    for (EdukiMultimedia e : edukiak) {
                        if (e.getIzenburua().equalsIgnoreCase(izenburuaBilatu)) {
                            System.out.println(e);
                            aurkituaIzenburua = true;
                        }
                    }
                    if (!aurkituaIzenburua)
                        System.out.println("Ez da aurkitu izenburu hori duen edukirik.");
                    break;
 //========================================================================================

                    
//========================================================================================
          
 //========================================================================================
             
 //========================================================================================
                case 7:  // PROGAMA AMAITU
                	System.out.println("Programa ixten... Eskerrik asko!");
                	 sc.close();
                     System.exit(0);
                     
                    break;
                                   
//========================================================================================
                default:
                    System.out.println("Aukera okerra. Saiatu berriro.");
                    break;
            }
 //========================================================================================           
        } while (aukera != 7 );

        sc.close();
    

}
    
    /* edukiaErakutsi Pantailan
     * Gordetako eduki guztiak pantailatik erakutsi.
     */
    public static void edukiakZerrendatu() {
            if (edukiak.isEmpty()) {
                    System.out.println("Ez dago eduikirik plataforman");
            } else {
                    System.out.println("\n--- Plataformako edukien zerrenda ---");
                    for (EdukiMultimedia edukia : edukiak) {
                            System.out.println(edukia.toString());
                    }
                    System.out.println("----------------------------");
            }
    

}
    // GASTU TOTALAK KALKULATU
    public double diruSarreraTotalakKalkulatu(int egunak) {
        double totala = 0;
        for (EdukiMultimedia e : edukiak) {
            totala += e.diruSarreraTotalakKalkulatu(egunak);
        }
        return totala;
    }
    
}
    
    
    
    // eduki bat gehitu  /boolean erantzun)
    
    // edukiaBilatu (izenburua emanda)
    
   
    
    // BalorazioAltuenaEman
    
    // adin bat eman eta adin horretarako egokia den  eduki arraya eman
    
    // irabazi totalak kalkulatu
   
