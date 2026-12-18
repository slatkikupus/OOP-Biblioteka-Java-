package Biblioteka;

public class Knjiga extends Publikacija {
    private String autor;
    private int brojStrana;

    public Knjiga(String naslov, int godina, String autor, int brojStrana) {
        super(naslov, godina);
        setAutor(autor);
        setBrojStrana(brojStrana);
    }

    public String getAutor() { return autor; }
    public void setAutor(String autor) {
        if (autor == null || autor.isBlank())
            throw new IllegalArgumentException("Autor ne sme biti prazan.");
        this.autor = autor;
    }

    public int getBrojStrana() { return brojStrana; }
    public void setBrojStrana(int brojStrana) {
        if (brojStrana <= 0)
            throw new IllegalArgumentException("Broj strana mora biti veći od 0.");
        this.brojStrana = brojStrana;
    }

    @Override
    public String opis() {
        return "Knjiga: " + getNaslov() + " (" + autor + ", " + getGodina() + ", " + brojStrana + " str.)";
    }

    @Override
    public double izracunajZakasninu(int dana) {
        return dana * 20.0;
    }
}