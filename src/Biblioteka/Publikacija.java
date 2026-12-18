package Biblioteka;

	public abstract class Publikacija implements Zakasnina {
    private String naslov;
    private int godina;
    private boolean pozajmljena;

    public Publikacija(String naslov, int godina) {
        setNaslov(naslov);
        setGodina(godina);
    }

    public String getNaslov() { return naslov; }
    public void setNaslov(String naslov) {
        if (naslov == null || naslov.isBlank())
            throw new IllegalArgumentException("Naslov ne sme biti prazan.");
        this.naslov = naslov;
    }

    public int getGodina() { return godina; }
    public void setGodina(int godina) {
        if (godina < 1400 || godina > 2026)
            throw new IllegalArgumentException("Neispravna godina.");
        this.godina = godina;
    }

    public boolean isPozajmljena() { return pozajmljena; }
    public void setPozajmljena(boolean pozajmljena) { this.pozajmljena = pozajmljena; }

    public abstract String opis();
}

