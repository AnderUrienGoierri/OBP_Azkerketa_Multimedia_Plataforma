package modeloa_UML;

import java.util.Arrays;

public class Telesaila extends EdukiMultimedia implements Reproduzigarria {
    private int denboraldiKopurua;
    private int atalKopurua;
    private boolean emisioan;

    public Telesaila(String izenburua, 
    		         String zuzendaria, 
	       		     int argitaratzeUrtea,
	       	         int  adinKalifikazioa,
	       	         int balorazioak,
			         int balorazioKopurua, 
			         int denboraldiKopurua, 
			         int atalKopurua,
			         boolean emisioan){
        super(izenburua,zuzendaria, argitaratzeUrtea, adinKalifikazioa, zuzendaria, balorazioak, balorazioKopurua);
        	this.setDenboraldiKopurua(denboraldiKopurua);
        	this.setAtalKopurua(atalKopurua);
        	this.setEmisioan(emisioan);
    }

 




	public int getDenboraldiKopurua() {
		return denboraldiKopurua;
	}



	public void setDenboraldiKopurua(int denboraldiKopurua) {
		this.denboraldiKopurua = denboraldiKopurua;
	}



	public int getAtalKopurua() {
		return atalKopurua;
	}



	public void setAtalKopurua(int atalKopurua) {
		this.atalKopurua = atalKopurua;
	}



	public boolean isEmisioan() {
		return emisioan;
	}



	public void setEmisioan(boolean emisioan) {
		this.emisioan = emisioan;
	}



    @Override
    public String toString() {
        return super.toString() + ", Denboraldi Kopurua: " + denboraldiKopurua + 
        		                  ", Atal Kopurua: " + atalKopurua + 
        		                  ", Emisioan: " + emisioan ;
    }











	@Override
	public String Play() {
		// TODO Auto-generated method stub
		return null;
	}
}

