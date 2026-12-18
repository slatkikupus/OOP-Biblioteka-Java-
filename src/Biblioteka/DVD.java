package Biblioteka;

public class DVD extends Publikacija {
    private int trajanje; // u minutima

    public DVD(String naslov, int godina, int trajanje) {
        super(naslov, godina);
        setTrajanje(trajanje);
    }

    public int getTrajanje() { return trajanje; }
    public void setTrajanje(int trajanje) {
        if (trajanje <= 0)
            throw new IllegalArgumentException("Trajanje mora biti veće od 0.");
        this.trajanje = trajanje;
    }

    @Override
    public String opis() {
        return "DVD: " + getNaslov() + " (" + trajanje + " min, " + getGodina() + ")";
    }

    @Override
    public double izracunajZakasninu(int dana) {
        return dana * 50.0;
    }
}