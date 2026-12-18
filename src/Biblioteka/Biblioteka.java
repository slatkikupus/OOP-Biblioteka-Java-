package Biblioteka;

import java.util.ArrayList;

public class Biblioteka {
    private ArrayList<Publikacija> publikacije = new ArrayList<>();
    private ArrayList<Clan> clanovi = new ArrayList<>();
    private ArrayList<Pozajmica> pozajmice = new ArrayList<>();

    public void dodajPublikaciju(Publikacija p) { publikacije.add(p); }
    public void dodajClana(Clan c) { clanovi.add(c); }

    public void prikaziPublikacije() {
        for (int i = 0; i < publikacije.size(); i++) {
            Publikacija p = publikacije.get(i);
            System.out.println(i + ". " + p.opis() + (p.isPozajmljena() ? " [pozajmljeno]" : ""));
        }
    }

    public void prikaziClanove() {
        for (int i = 0; i < clanovi.size(); i++) {
            System.out.println(i + ". " + clanovi.get(i));
        }
    }

    public void prikaziPozajmice() {
        for (Pozajmica p : pozajmice) {
            System.out.println(p);
        }
    }

    public void pozajmi(int indeksClana, int indeksPublikacije) {
        Clan c = clanovi.get(indeksClana);
        Publikacija p = publikacije.get(indeksPublikacije);
        if (p.isPozajmljena())
            throw new IllegalStateException("Publikacija je već pozajmljena.");
        p.setPozajmljena(true);
        pozajmice.add(new Pozajmica(c, p));
    }

    // vraća iznos zakasnine
    public double vrati(int indeksPublikacije, int daniKasnjenja) {
        Publikacija p = publikacije.get(indeksPublikacije);
        for (Pozajmica poz : pozajmice) {
            if (poz.getPublikacija() == p && !poz.isVracena()) {
                poz.setVracena(true);
                p.setPozajmljena(false);
                return p.izracunajZakasninu(daniKasnjenja); // polimorfizam
            }
        }
        throw new IllegalStateException("Ta publikacija nije pozajmljena.");
    }
}