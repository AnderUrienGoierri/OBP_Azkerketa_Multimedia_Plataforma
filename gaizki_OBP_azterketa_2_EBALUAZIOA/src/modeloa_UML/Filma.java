package modeloa_UML;


public class Filma extends EdukiMultimedia implements Reproduzigarria  {
    private String kategoria;
    private boolean sariaDu;

    public Filma(String izenburua, 
	       		 String zuzendaria, 
	       		 int argitaratzeUrtea,
	       	     String  adinKalifikazioa,
	       	     int balorazioak[],
			     int balorazioKopurua, 
			     String kategoria, 
			     boolean sariaDu){
        super(izenburua,zuzendaria, argitaratzeUrtea, adinKalifikazioa, balorazioak, balorazioKopurua);
        	this.kategoria = kategoria;
        	this.sariaDu = sariaDu;
    }

    public String getKategoria() {
        return kategoria;
    }

    public void setKategoria(String kategoria) {
        this.kategoria = kategoria;
    }

    public boolean isSariaDu() {
        return sariaDu;
    }

    @Override
    public String toString() {
        return super.toString() + ", Kategoria: " + kategoria + ", sariaDu: " + sariaDu;
    }

	@Override
	public double alokairuPrezioaKalkulatu(int egunak) {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public String Play() {
		// TODO Auto-generated method stub
		return null;
	}
}