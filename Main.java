import java.util.ArrayList;

// 1
abstract class Pracownik {
    private final String idPracownika; 
    private String imie;
    private String nazwisko;
    private double stawkaBazowa;

    public Pracownik(String idPracownika, String imie, String nazwisko, double stawkaBazowa) {
        this.idPracownika = idPracownika;
        this.imie = imie;
        this.nazwisko = nazwisko;
        this.stawkaBazowa = stawkaBazowa;
    }

   
    public String getIdPracownika() {
        return idPracownika;
    }

    public String getImie() {
        return imie;
    }

    public String getNazwisko() {
        return nazwisko;
    }

    public double getStawkaBazowa() {
        return stawkaBazowa;
    }

   
    public final String pobierzIdPracownika() {
        return "ID: " + idPracownika + " - " + imie + " " + nazwisko;
    }

    public double obliczKosztMiesieczny() {
        return stawkaBazowa;
    }

    
    public String przedstawSie() {
        return "Jestem " + imie + " " + nazwisko + " (ID: " + idPracownika + ")";
    }

   
    @Override
    public String toString() {
        return String.format("[%s] %s %s, stawka: %.2f PLN", 
               idPracownika, imie, nazwisko, stawkaBazowa);
    }

   
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Pracownik pracownik = (Pracownik) obj;
        return idPracownika.equals(pracownik.idPracownika);
    }

    @Override
    public int hashCode() {
        return idPracownika.hashCode();
    }
}

// 2
class Programista extends Pracownik {
    private String glownyJezyk;
    private int liczbaRepozytoriow;

    public Programista(String idPracownika, String imie, String nazwisko, 
                       double stawkaBazowa, String glownyJezyk, int liczbaRepozytoriow) {
        super(idPracownika, imie, nazwisko, stawkaBazowa);
        this.glownyJezyk = glownyJezyk;
        this.liczbaRepozytoriow = liczbaRepozytoriow;
    }

   
    @Override
    public double obliczKosztMiesieczny() {
        double nadwyzka = liczbaRepozytoriow * 200.0;
        return super.obliczKosztMiesieczny() + nadwyzka;
    }

 
    @Override
    public String przedstawSie() {
        return super.przedstawSie() + " -> Programista, główny język: " + glownyJezyk;
    }

   
    public void wypiszTechnologie() {
        System.out.println("  Technologie: " + glownyJezyk + ", liczba repozytoriów: " + liczbaRepozytoriow);
    }

    @Override
    public String toString() {
        return super.toString() + String.format(" [Programista, język: %s, repo: %d]", 
               glownyJezyk, liczbaRepozytoriow);
    }
}

// 3
class Tester extends Pracownik {
    private boolean czyAutomatyzujacy;
    private int liczbaScenariuszy;

    public Tester(String idPracownika, String imie, String nazwisko, 
                  double stawkaBazowa, boolean czyAutomatyzujacy, int liczbaScenariuszy) {
        super(idPracownika, imie, nazwisko, stawkaBazowa);
        this.czyAutomatyzujacy = czyAutomatyzujacy;
        this.liczbaScenariuszy = liczbaScenariuszy;
    }

    
    @Override
    public double obliczKosztMiesieczny() {
        double nadwyzka = czyAutomatyzujacy ? 1500.0 : 0.0;
        return super.obliczKosztMiesieczny() + nadwyzka;
    }

    @Override
    public String przedstawSie() {
        String typ = czyAutomatyzujacy ? "Tester automatyzujący" : "Tester manualny";
        return super.przedstawSie() + " -> " + typ + ", liczba scenariuszy: " + liczbaScenariuszy;
    }

 
    public void uruchomRaportTestow() {
        System.out.println("  Raport testów: " + liczbaScenariuszy + " scenariuszy testowych");
        if (czyAutomatyzujacy) {
            System.out.println("  Testy zautomatyzowane: TAK");
        } else {
            System.out.println("  Testy zautomatyzowane: NIE");
        }
    }

   
    public boolean isCzyAutomatyzujacy() {
        return czyAutomatyzujacy;
    }

    public int getLiczbaScenariuszy() {
        return liczbaScenariuszy;
    }

    @Override
    public String toString() {
        return super.toString() + String.format(" [Tester, automatyzacja: %s, scenariusze: %d]", 
               czyAutomatyzujacy ? "tak" : "nie", liczbaScenariuszy);
    }
}

// 4
class ZespolProjektowy {
    private String nazwaProjektu;
    private ArrayList<Pracownik> pracownicy;

    public ZespolProjektowy(String nazwaProjektu) {
        this.nazwaProjektu = nazwaProjektu;
        this.pracownicy = new ArrayList<>();
    }

    public void dodajPracownika(Pracownik pracownik) {
        pracownicy.add(pracownik);
        System.out.println("Dodano: " + pracownik.przedstawSie());
    }

    public void wypiszSkladZespolu() {
        System.out.println("\n=== SKŁAD ZESPOŁU PROJEKTU: " + nazwaProjektu.toUpperCase() + " ===");
        for (Pracownik p : pracownicy) {
            System.out.println(p);
        }
        System.out.println("=========================================\n");
    }

    public double policzLacznyKoszt() {
        double suma = 0.0;
        for (Pracownik p : pracownicy) {
            suma += p.obliczKosztMiesieczny();
        }
        return suma;
    }

    public Pracownik znajdzPoId(String idPracownika) {
        for (Pracownik p : pracownicy) {
            if (p.getIdPracownika().equals(idPracownika)) {
                return p;
            }
        }
        return null;
    }

    public void wypiszProgramistow() {
        System.out.println("--- PROGRAMIŚCI W ZESPOLE ---");
        for (Pracownik p : pracownicy) {
            if (p instanceof Programista) {
                Programista prog = (Programista) p;
                System.out.print(prog.getImie() + " " + prog.getNazwisko() + " - ");
                prog.wypiszTechnologie();
            }
        }
    }

    public void wypiszTesterowAutomatyzujacych() {
        System.out.println("--- TESTERZY AUTOMATYZUJĄCY ---");
        for (Pracownik p : pracownicy) {
            if (p instanceof Tester) {
                Tester tester = (Tester) p;
                if (tester.isCzyAutomatyzujacy()) {
                    System.out.print(tester.getImie() + " " + tester.getNazwisko() + " - ");
                    tester.uruchomRaportTestow();
                }
            }
        }
    }
}

// 5
public class Main {
    public static void main(String[] args) {
        System.out.println("===== SYSTEM ZARZĄDZANIA ZESPOŁEM PROJEKTOWYM =====\n");
        
        ZespolProjektowy zespol = new ZespolProjektowy("Campus App");

        Pracownik p1 = new Programista("E-101", "Anna", "Maj", 12000.0, "Java", 4);
        Pracownik p2 = new Tester("E-201", "Piotr", "Lis", 9800.0, true, 25);
        Pracownik p3 = new Programista("E-102", "Karol", "Wojcik", 11500.0, "Kotlin", 3);
        Pracownik p4 = new Tester("E-202", "Magda", "Nowak", 9500.0, false, 15);
        Pracownik p5 = new Tester("E-203", "Tomasz", "Kowalski", 10200.0, true, 30);

        zespol.dodajPracownika(p1);
        zespol.dodajPracownika(p2);
        zespol.dodajPracownika(p3);
        zespol.dodajPracownika(p4);
        zespol.dodajPracownika(p5);

        zespol.wypiszSkladZespolu();

        System.out.printf("Łączny koszt zespołu: %.2f PLN\n", zespol.policzLacznyKoszt());
        
        System.out.println("\n=== PREZENTACJA PRACOWNIKÓW (POLIMORFIZM) ===");
        System.out.println(p1.przedstawSie());
        System.out.println(p2.przedstawSie());
        System.out.println(p3.przedstawSie());
        System.out.println(p4.przedstawSie());

        System.out.println("\n=== DEMONSTRACJA instanceof I BEZPIECZNEGO CASTOWANIA ===");
        
        if (p1 instanceof Programista) {
            Programista programista = (Programista) p1;
            System.out.println("Szczegóły dla " + programista.getImie() + ":");
            programista.wypiszTechnologie();
        }

        if (p2 instanceof Tester) {
            Tester tester = (Tester) p2;
            System.out.println("Szczegóły dla " + tester.getImie() + ":");
            tester.uruchomRaportTestow();
        }

        zespol.wypiszProgramistow();
        zespol.wypiszTesterowAutomatyzujacych();

        System.out.println("\n=== DEMONSTRACJA equals() ===");
        Tester testowyTester = new Tester("E-201", "Inne", "Dane", 9000.0, false, 10);
        System.out.println("Czy " + p2.getImie() + " " + p2.getNazwisko() + 
                          " jest tym samym co testowy tester? " + p2.equals(testowyTester));
        
        Tester testowyTester2 = new Tester("E-999", "Adam", "Nowak", 10000.0, true, 20);
        System.out.println("Czy " + p2.getImie() + " " + p2.getNazwisko() + 
                          " jest tym samym co inny tester? " + p2.equals(testowyTester2));

        System.out.println("\n=== DEMONSTRACJA FINAL METODY ===");
        System.out.println(p1.pobierzIdPracownika());
        System.out.println(p2.pobierzIdPracownika());

        System.out.println("\n===== KONIEC RAPORTU =====");
    }
}