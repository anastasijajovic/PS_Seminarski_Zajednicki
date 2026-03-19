package domen;

import java.io.Serializable;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class StavkaSpecifikacije implements ApstraktniDomenskiObjekat {

    private int redBr;
    private String nazivStavke;
    private int kolicina;
    private double cena;
    private Materijal materijal;
    private Specifikacija specifikacija;  // ovo drži idSpec
    private double ukupno;

    public StavkaSpecifikacije() {
    }

    public StavkaSpecifikacije(int redBr, String nazivStavke, 
            int kolicina, double cena, Materijal materijal, 
            Specifikacija specifikacija, double ukupno) {
        this.redBr = redBr;
        this.nazivStavke = nazivStavke;
        this.kolicina = kolicina;
        this.cena = cena;
        this.materijal = materijal;
        this.specifikacija = specifikacija;
        this.ukupno = ukupno;
    }

    public StavkaSpecifikacije(int redBr, String nazivStavke, int kolicina, double cena, Materijal materijal, int idSpec, double ukupno) {
        this.redBr = redBr;
        this.nazivStavke = nazivStavke;
        this.kolicina = kolicina;
        this.cena = cena;
        this.materijal = materijal;
        this.ukupno = ukupno;
        // kreiramo minimalnu Specifikacija sa id-jem
        this.specifikacija = new Specifikacija();
        this.specifikacija.setIdSpecifikacija(idSpec);
    }

    public int getRedBr() {
        return redBr;
    }

    public void setRedBr(int redBr) {
        this.redBr = redBr;
    }

    public String getNazivStavke() {
        return nazivStavke;
    }

    public void setNazivStavke(String nazivStavke) {
        this.nazivStavke = nazivStavke;
    }

    public int getKolicina() {
        return kolicina;
    }

    public void setKolicina(int kolicina) {
        this.kolicina = kolicina;
    }

    public double getCena() {
        return cena;
    }

    public void setCena(double cena) {
        this.cena = cena;
    }

    public Materijal getMaterijal() {
        return materijal;
    }

    public void setMaterijal(Materijal materijal) {
        this.materijal = materijal;
    }

    public Specifikacija getSpecifikacija() {
        return specifikacija;
    }

    public void setSpecifikacija(Specifikacija specifikacija) {
        this.specifikacija = specifikacija;
    }

    public double getUkupno() {
        return ukupno;
    }

    public void setUkupno(double ukupno) {
        this.ukupno = ukupno;
    }

    // ---------------- HASH, EQUALS, TO STRING ----------------
    @Override
    public int hashCode() {
        return 7;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        StavkaSpecifikacije other = (StavkaSpecifikacije) obj;
        return Objects.equals(this.nazivStavke, other.nazivStavke);
    }

    @Override
    public String toString() {
        return "StavkaSpecifikacije{"
                + "redBr=" + redBr
                + ", nazivStavke='" + nazivStavke + '\''
                + ", kolicina=" + kolicina
                + ", cena=" + cena
                + ", materijal=" + materijal
                + ", idSpec=" + (specifikacija != null ? specifikacija.getIdSpecifikacija() : null)
                + ", ukupno=" + ukupno
                + '}';
    }

    // ---------------- APO METODE ZA SQL ----------------
    @Override
    public String vratiNazivTabele() {
        return "stavkaspecifikacije";
    }

    @Override
    public String vratiKoloneZaUbacivanje() {
        return "specifikacija,nazivStavke,kolicina,cena,materijal,ukupno";
    }

@Override
public String vratiVrednostiZaUbacivanje() {
    // Dodat zarez pre prvog navodnika
    return specifikacija.getIdSpecifikacija() + ", '" + nazivStavke + "', " + kolicina + ", " + cena + ", " + materijal.getIdMaterijal() + ", " + ukupno;
}

    @Override
    public String vratiPrimarniKljuc() {
        return "stavkaspecifikacije.redBr=" + redBr + " AND stavkaspecifikacije.specifikacija=" + specifikacija.getIdSpecifikacija();
    }

    @Override
    public String vratiVrednostiZaIzmenu() {
        return "specifikacija=" + specifikacija.getIdSpecifikacija() + ", nazivStavke='" + nazivStavke + "', kolicina=" + kolicina
                + ", cena=" + cena + ", materijal=" + materijal.getIdMaterijal() + ", ukupno=" + ukupno;
    }

    @Override
    public List<ApstraktniDomenskiObjekat> vratiListu(ResultSet rs) throws Exception {
        List<ApstraktniDomenskiObjekat> lista = new ArrayList<>();

        while (rs.next()) {
            // ---------------- StavkaSpecifikacije ----------------
            int redBr = rs.getInt("stavkaspecifikacije.redBr");
            String nazivStavke = rs.getString("stavkaspecifikacije.nazivStavke");
            int kolicina = rs.getInt("stavkaspecifikacije.kolicina");
            double cena = rs.getDouble("stavkaspecifikacije.cena");
            double ukupno = rs.getDouble("stavkaspecifikacije.ukupno");
            int idSpec = rs.getInt("stavkaspecifikacije.specifikacija");

            // ---------------- Materijal ----------------
            int idMaterijal = rs.getInt("m.idMaterijal");
            String nazivMaterijala = rs.getString("m.nazivMaterijala");
            double cenaM = rs.getDouble("m.cena");
            Materijal m = new Materijal(idMaterijal, nazivMaterijala, cenaM);

            // ---------------- Kreiranje Stavke ----------------
            // Kreiramo minimalnu Specifikacija samo sa id-jem
            Specifikacija s = new Specifikacija();
            s.setIdSpecifikacija(idSpec);

            StavkaSpecifikacije stavka = new StavkaSpecifikacije(
                    redBr, nazivStavke, kolicina, cena, m, s, ukupno
            );

            lista.add(stavka);
        }

        return lista;
    }

    @Override
    public ApstraktniDomenskiObjekat vratiObjekatIzRS(ResultSet rs) throws Exception {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public String joinUslov() {
        return " JOIN materijal m ON m.idMaterijal = stavkaSpecifikacije.materijal";
    }

    @Override
    public String whereUslov() {
        // Ako je specifikacija postavljena, filtriraj po njenom ID-u
        if (specifikacija != null && specifikacija.getIdSpecifikacija() != 0) {
            return " WHERE stavkaSpecifikacije.specifikacija = " + specifikacija.getIdSpecifikacija();
        }
        return "";
    }
}
