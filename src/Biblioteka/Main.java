package Biblioteka;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Biblioteka b = new Biblioteka();
        Scanner sc = new Scanner(System.in);

        // probni podaci
        b.dodajPublikaciju(new Knjiga("Na Drini ćuprija", 1945, "Ivo Andrić", 340));
        b.dodajPublikaciju(new Casopis("National Geographic", 2023, 5));
        b.dodajPublikaciju(new DVD("Inception", 2010, 148));
        b.dodajClana(new Clan("Marko Marković", "marko@mail.com"));

        int izbor;
        do {
            System.out.println("\n--- BIBLIOTEKA ---");
            System.out.println("1. Prikaži publikacije");
            System.out.println("2. Prikaži članove");
            System.out.println("3. Dodaj člana");
            System.out.println("4. Pozajmi");
            System.out.println("5. Vrati");
            System.out.println("6. Prikaži pozajmice");
            System.out.println("0. Izlaz");
            System.out.print("Izbor: ");
            izbor = Integer.parseInt(sc.nextLine());

            try {
                switch (izbor) {
                    case 1: b.prikaziPublikacije(); break;
                    case 2: b.prikaziClanove(); break;
                    case 3:
                        System.out.print("Ime: ");
                        String ime = sc.nextLine();
                        System.out.print("Email: ");
                        String email = sc.nextLine();
                        b.dodajClana(new Clan(ime, email));
                        break;
                    case 4:
                        b.prikaziClanove();
                        System.out.print("Indeks člana: ");
                        int c = Integer.parseInt(sc.nextLine());
                        b.prikaziPublikacije();
                        System.out.print("Indeks publikacije: ");
                        int p = Integer.parseInt(sc.nextLine());
                        b.pozajmi(c, p);
                        System.out.println("Pozajmljeno.");
                        break;
                    case 5:
                        b.prikaziPublikacije();
                        System.out.print("Indeks publikacije: ");
                        int i = Integer.parseInt(sc.nextLine());
                        System.out.print("Dana kašnjenja (0 ako nema): ");
                        int dana = Integer.parseInt(sc.nextLine());
                        System.out.println("Zakasnina: " + b.vrati(i, dana) + " din");
                        break;
                    case 6: b.prikaziPozajmice(); break;
                    case 0: System.out.println("Doviđenja!"); break;
                    default: System.out.println("Nepoznata opcija.");
                }
            } catch (IllegalArgumentException | IllegalStateException | IndexOutOfBoundsException e) {
                System.out.println("Greška: " + e.getMessage());
            }
        } while (izbor != 0);

        sc.close();
    }
}
