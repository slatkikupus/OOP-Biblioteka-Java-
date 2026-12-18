package Biblioteka;

import java.time.LocalDate;

public class Pozajmica {
    private Clan clan;
    private Publikacija publikacija;
    private LocalDate datum;
    private boolean vracena;

    public Pozajmica(Clan clan, Publikacija publikacija) {
        if (clan == null || publikacija == null)
            throw new IllegalArgumentException("Član i publikacija su obavezni.");
        this.clan = clan;
        this.publikacija = publikacija;
        this.datum = LocalDate.now();
    }

    public Clan getClan() { return clan; }
    public Publikacija getPublikacija() { return publikacija; }
    public LocalDate getDatum() { return datum; }
    public boolean isVracena() { return vracena; }
    public void setVracena(boolean vracena) { this.vracena = vracena; }

    @Override
    public String toString() {
        return clan.getIme() + " -> " + publikacija.getNaslov() + " (" + datum + ")"
                + (vracena ? " [vraćeno]" : " [kod člana]");
    }
}
