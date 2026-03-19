/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package domen;

import java.io.Serializable;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 *
 * @author Korisnik
 */
public class Specifikacija implements ApstraktniDomenskiObjekat {

    private int idSpecifikacija;
    private Double ukupanIznos;
    private java.util.Date vremeIzdavanja;
    private Radnik radnik;
    private Klijent klijent;
    private List<StavkaSpecifikacije> stavke = new ArrayList<>();

    public Specifikacija() {
    }

    public Specifikacija(int idSpecifikacija, double ukupanIznos, Date vremeIzdavanja, 
            Radnik radnik, Klijent klijent) {
        this.idSpecifikacija = idSpecifikacija;
        this.ukupanIznos = ukupanIznos;
        this.vremeIzdavanja = vremeIzdavanja;
        this.radnik = radnik;
        this.klijent = klijent;
    }

    public int getIdSpecifikacija() {
        return idSpecifikacija;
    }

    public void setIdSpecifikacija(int idSpecifikacija) {
        this.idSpecifikacija = idSpecifikacija;
    }

    public Double getUkupanIznos() {
        return ukupanIznos;
    }

    public void setUkupanIznos(Double ukupanIznos) {
        this.ukupanIznos = ukupanIznos;
    }

    public Date getVremeIzdavanja() {
        return vremeIzdavanja;
    }

    public void setVremeIzdavanja(Date vremeIzdavanja) {
        this.vremeIzdavanja = vremeIzdavanja;
    }

    public Radnik getRadnik() {
        return radnik;
    }

    public void setRadnik(Radnik radnik) {
        this.radnik = radnik;
    }

    public Klijent getKlijent() {
        return klijent;
    }

    public void setKlijent(Klijent klijent) {
        this.klijent = klijent;
    }

    public List<StavkaSpecifikacije> getStavke() {
        return stavke;
    }

    public void setStavke(List<StavkaSpecifikacije> stavke) {
        this.stavke = stavke;
    }

    @Override
    public int hashCode() {
        int hash = 7;
        return hash;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final Specifikacija other = (Specifikacija) obj;
        return this.idSpecifikacija == other.idSpecifikacija;
    }

    @Override
    public String toString() {
        return "Specifikacija{" + "idSpecifikacija=" + idSpecifikacija + ", ukupanIznos=" + ukupanIznos + ", vremeIzdavanja=" + vremeIzdavanja + ", radnik=" + radnik + ", klijent=" + klijent + ", stavke=" + stavke + '}';
    }

    @Override
    public String vratiNazivTabele() {
        return "specifikacija";
    }

    @Override
    public String vratiKoloneZaUbacivanje() {
        return "ukupanIznos,vremeIzdavanja,radnik,klijent";
    }

    @Override
    public String vratiVrednostiZaUbacivanje() {
        java.sql.Date datumSql = new java.sql.Date(vremeIzdavanja.getTime());
        // Dodat zarez i razmak pre navodnika za datum
        return ukupanIznos + ", '" + datumSql + "', " + radnik.getIdRadnik() + ", " + klijent.getIdKlijent();
    }

    @Override
    public String vratiPrimarniKljuc() {
        return "specifikacija.idSpecifikacija=" + idSpecifikacija;
    }

    @Override
    public String vratiVrednostiZaIzmenu() {
        java.sql.Date datumSql = new java.sql.Date(vremeIzdavanja.getTime());
        return "ukupanIznos=" + ukupanIznos + ", vremeIzdavanja='" + datumSql + "', radnik=" + radnik.getIdRadnik() + ", klijent=" + klijent.getIdKlijent();
    }

    @Override
    public List<ApstraktniDomenskiObjekat> vratiListu(ResultSet rs) throws Exception {
        List<ApstraktniDomenskiObjekat> lista = new ArrayList<>();

        while (rs.next()) {
            // --- Specifikacija ---
            int idSpecifikacija = rs.getInt("specifikacija.idSpecifikacija");
            double ukupanIznos = rs.getDouble("specifikacija.ukupanIznos");
            java.util.Date vremeIzdavanja = rs.getDate("specifikacija.vremeIzdavanja");

            // --- Radnik ---
            int idRadnik = rs.getInt("r.idRadnik");
            String imeRadnika = rs.getString("r.imeRadnika");
            String prezimeRadnika = rs.getString("r.prezimeRadnika");
            Radnik radnik = new Radnik(idRadnik, imeRadnika, prezimeRadnika, -1);

            // --- Klijent ---
            int idKlijent = rs.getInt("k.idKlijent");
            int brojSpecifikacijaDoSad = rs.getInt("k.brojSpecifikacijaDoSad");

            Klijent klijent;
            String imeFL = rs.getString("fl.imeFizickogLica");
            String prezimeFL = rs.getString("fl.prezimeFizickogLica");
            String nazivPL = rs.getString("pl.nazivPravnogLica");

            if (imeFL != null && prezimeFL != null) {
                klijent = new FizickoLice(imeFL, prezimeFL,
                        rs.getString("fl.adresaFizickogLica"),
                        rs.getString("fl.brojTelefonaFizickogLica"),
                        idKlijent,
                        brojSpecifikacijaDoSad);
            } else if (nazivPL != null) {
                klijent = new PravnoLice(nazivPL,
                        rs.getString("pl.adresaPravnogLica"),
                        rs.getString("pl.brojTelefonaPravnogLica"),
                        rs.getString("pl.faksPravnogLica"),
                        idKlijent,
                        brojSpecifikacijaDoSad);
            } else {
                // fallback, ako nema klijenta
                klijent = null;
            }

            Specifikacija s = new Specifikacija(idSpecifikacija, ukupanIznos, vremeIzdavanja, radnik, klijent);
            s.setStavke(new ArrayList<>()); // prazne stavke za sada
            lista.add(s);
        }

        return lista;
    }

    @Override
    public ApstraktniDomenskiObjekat vratiObjekatIzRS(ResultSet rs) throws Exception {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public String whereUslov() {
        List<String> uslovi = new ArrayList<>();

        // ID je verovatno int, pa je 0 znak da nije unet
        if (idSpecifikacija != 0) {
            uslovi.add("specifikacija.idSpecifikacija = " + idSpecifikacija);
        }

        // POPRAVKA: Prvo proveravamo da li je null, pa onda vrednost
        if (ukupanIznos != null && ukupanIznos != 0) {
            // Ovde si stavio <=, što je super za filtriranje "do određenog iznosa"
            uslovi.add("specifikacija.ukupanIznos <= " + ukupanIznos);
        }

        if (vremeIzdavanja != null) {
            java.sql.Date datumSql = new java.sql.Date(vremeIzdavanja.getTime());
            uslovi.add("specifikacija.vremeIzdavanja = '" + datumSql + "'");
        }

        if (radnik != null && radnik.getIdRadnik() != 0) {
            uslovi.add("r.idRadnik = " + radnik.getIdRadnik());
        }

        if (klijent != null && klijent.getIdKlijent() != 0) {
            uslovi.add("k.idKlijent = " + klijent.getIdKlijent());
        }

        if (uslovi.isEmpty()) {
            return "";
        }

        return " WHERE " + String.join(" AND ", uslovi);
    }

    @Override
    public String joinUslov() {
        return " JOIN radnik r ON r.idRadnik = specifikacija.radnik "
                + " JOIN klijent k ON k.idKlijent = specifikacija.klijent "
                + " LEFT JOIN fizickolice fl ON fl.idKlijent = k.idKlijent "
                + " LEFT JOIN pravnolice pl ON pl.idKlijent = k.idKlijent";

    }

}
