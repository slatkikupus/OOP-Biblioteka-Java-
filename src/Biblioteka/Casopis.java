package Biblioteka;

public class Casopis extends Publikacija {
    private int brojIzdanja;

    public Casopis(String naslov, int godina, int brojIzdanja) {
        super(naslov, godina);
        setBrojIzdanja(brojIzdanja);
    }

    public int getBrojIzdanja() { return brojIzdanja; }
    public void setBrojIzdanja(int brojIzdanja) {
        if (brojIzdanja <= 0)
            throw new IllegalArgumentException("Broj izdanja mora biti veći od 0.");
        this.brojIzdanja = brojIzdanja;
    }

    @Override
    public String opis() {
        return "Časopis: " + getNaslov() + " (br. " + brojIzdanja + ", " + getGodina() + ")";
    }

    @Override
    public double izracunajZakasninu(int dana) {
        return dana * 10.0;
    }
}
