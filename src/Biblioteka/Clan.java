package Biblioteka;

public class Clan {
    private String ime;
    private String email;

    public Clan(String ime, String email) {
        setIme(ime);
        setEmail(email);
    }

    public String getIme() { return ime; }
    public void setIme(String ime) {
        if (ime == null || ime.isBlank())
            throw new IllegalArgumentException("Ime ne sme biti prazno.");
        this.ime = ime;
    }

    public String getEmail() { return email; }
    public void setEmail(String email) {
        if (email == null || !email.contains("@"))
            throw new IllegalArgumentException("Neispravan email.");
        this.email = email;
    }

    @Override
    public String toString() {
        return ime + " (" + email + ")";
    }
}
