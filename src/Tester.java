public class Tester extends Pracownik {
    private boolean czyAutomatyzujacy;
    private int liczbaScenariuszy;

    public Tester(String idPracownika, String imie, String nazwisko, double stawkaBazowa, boolean czyAutomatyzujacy, int liczbaScenariuszy) {
        super(idPracownika, imie, nazwisko, stawkaBazowa);
        this.czyAutomatyzujacy = czyAutomatyzujacy;
        this.liczbaScenariuszy = liczbaScenariuszy;
    }
    @Override
    public double obliczKosztMiesieczny() {
        return super.getStawkaBazowa();
    }
    @Override
    public String przedstawSie() {
        String typ = czyAutomatyzujacy ? "automatyzującym" : "manualnym";
        return super.przedstawSie() + " i jestem testerem " + typ + ".";
    }
    public void uruchomRaportTestow() {
        System.out.println("Uruchomiono raport dla " + liczbaScenariuszy + " scenariuszy testowych.");
    }
    public boolean isCzyAutomatyzujacy() {
        return czyAutomatyzujacy;
    }
    public int getLiczbaScenariuszy() {
        return liczbaScenariuszy;
    }
    @Override
    public String toString() {
        return "Tester{" +
                "idPracownika='" + pobierzIdPracownika() + '\'' +
                ", imie='" + getImie() + '\'' +
                ", nazwisko='" + getNazwisko() + '\'' +
                ", stawkaBazowa=" + getStawkaBazowa() +
                ", czyAutomatyzujacy=" + czyAutomatyzujacy +
                ", liczbaScenariuszy=" + liczbaScenariuszy +
                '}';
    }
}