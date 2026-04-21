public class Programista extends Pracownik {
    private String glownyJezyk;
    private int liczbaRepozytoriow;

    public Programista(String idPracownika, String imie, String nazwisko, double stawkaBazowa, String glownyJezyk, int liczbaRepozytoriow) {
        super(idPracownika, imie, nazwisko, stawkaBazowa);
        this.glownyJezyk = glownyJezyk;
        this.liczbaRepozytoriow = liczbaRepozytoriow;
    }
    @Override
    public double obliczKosztMiesieczny() {
        return super.getStawkaBazowa();
    }
    @Override
    public String przedstawSie() {
        return super.przedstawSie() + " i jestem programistą " + glownyJezyk + ".";
    }
    public void wypiszTechnologie() {
        System.out.println("Główna technologia/język: " + glownyJezyk);
    }
    @Override
    public String toString() {
        return "Programista{" +
                "idPracownika='" + pobierzIdPracownika() + '\'' +
                ", imie='" + getImie() + '\'' +
                ", nazwisko='" + getNazwisko() + '\'' +
                ", stawkaBazowa=" + getStawkaBazowa() +
                ", glownyJezyk='" + glownyJezyk + '\'' +
                ", liczbaRepozytoriow=" + liczbaRepozytoriow +
                '}';
    }
}
