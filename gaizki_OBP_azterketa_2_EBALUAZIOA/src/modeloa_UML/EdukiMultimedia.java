package modeloa_UML;

public abstract class EdukiMultimedia {

	 // Atributuak (protected atributuak jartzen ditugu oinordekoek erabili ahal izateko)
		
	//EdukiMultimedia guztiek izango dituzten atributuak:
	 protected String izenburua;
	 protected String zuzendaria;
	 protected int argitaratzeUrtea;
	 protected int iraupenaMinutuak;
	 protected String  adinKalifikazioa; // "TP", "+7", "+13", "+16", "+18",
	 protected int balorazioak;
	 protected int balorazioKopurua;
	 
	 
	// ================================================================================================
	// Eraikitzailea (Konstruktorea)
	//=================================================================================================
	 public EdukiMultimedia(String izenburua, 
	 			       		String zuzendaria, 
	 			       		int argitaratzeUrtea,
	 			       		int iraupenaMinutuak,
	 			       	    String  adinKalifikazioa,
	 			       	    int balorazioak,
							int balorazioKopurua){
	                        	this.izenburua = izenburua;
	                        	this.izenburua = izenburua;
	                        	this.argitaratzeUrtea = argitaratzeUrtea;
	                        	this.iraupenaMinutuak = iraupenaMinutuak;
	                        	this.adinKalifikazioa = adinKalifikazioa;
	                        	this.balorazioak = balorazioak;
	                        	this.balorazioKopurua = balorazioKopurua;
	                        	
	 }
	 
	public EdukiMultimedia(String izenburua2, String zuzendaria2, int argitaratzeUrtea2, String adinKalifikazioa2,
			int[] balorazioak2, int balorazioKopurua2) {
		// TODO Auto-generated constructor stub
	}

	 // ================================================================================================
	// Getters eta Setters
	//=================================================================================================
	 public String getIzenburua() {
	    return izenburua;
	 }
	 public void setIzenburua(String marka) {
	    this.izenburua = marka;
	 }
	 
	//========================================
	 public String getZuzendaria() {
	    return zuzendaria;
	 }
	 public void setZuzendaria(String zuzendaria) {
	    this.zuzendaria = zuzendaria;
	 }
	 
	 
	//========================================
	 public int getIraupenaMinutuak() {
	    return iraupenaMinutuak;
	 }
	 public void setIraupenaMinutuak(int iraupenaMinutuak) {
	    this.iraupenaMinutuak = iraupenaMinutuak;
	 }
	 
	 
	//========================================
	 public int getArgitaratzeUrtea() {
	    return argitaratzeUrtea;
	 }
	 public void setArgitaratzeUrtea(int argitaratzeUrtea) {
	    this.argitaratzeUrtea = argitaratzeUrtea;
	 }
	 
	//========================================
	 public String getAdinKalifikazioa() {
	    return adinKalifikazioa;
	 }
	 public String setAdinKalifikazioa(String adinKalifikazioa) {
	    return this.adinKalifikazioa = adinKalifikazioa;
	 }
	 
		//========================================
	 public int getBalorazioak() {
	    return balorazioak;
	 }
	 public void setBalorazioak(int balorazioak) {
	    this.balorazioak = balorazioak;
	 }
	 
	// =================================================================================================
	 // batazbestekoa kalkulatu
	 
	 
	 // adin bat sartu eta eduki bakoitzaren BAI/EZ balorazioa buelattu adinaren arabera
	 
	 //hasierako informazioa pantailaratu
	 
	 
	// =================================================================================================
	 // PANTAILAN edukiak erakusteko  metodoa:
	 // toString 
	 @Override
	 public String toString() {
	     return "Izenburua: " + izenburua + ", Zuzendaria: " + zuzendaria + 
	            ", ArgitaratzeUrtea: " + argitaratzeUrtea + ", iraupenaMIN: " + iraupenaMinutuak + ", AdinKalifikazioa: " + adinKalifikazioa +
	            "balorazioak: " + balorazioak + "BalorazioKopurua: " + balorazioKopurua;
	 }
}




