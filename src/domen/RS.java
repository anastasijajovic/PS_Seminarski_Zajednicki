/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package domen;

import java.io.Serializable;
import java.sql.ResultSet;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Objects;

/**
 *
 * @author Korisnik
 */
public class RS implements ApstraktniDomenskiObjekat{
    private Radnik radnik;
    private Smena smena;
    private Date datumSmene;

    public RS() {
    }

    public RS(Radnik radnik, Smena smena, Date datumSmene) {
        this.radnik = radnik;
        this.smena = smena;
        this.datumSmene = datumSmene;
    }

    public Radnik getRadnik() {
        return radnik;
    }

    public void setRadnik(Radnik radnik) {
        this.radnik = radnik;
    }

    public Smena getSmena() {
        return smena;
    }

    public void setSmena(Smena smena) {
        this.smena = smena;
    }

    public Date getDatumSmene() {
        return datumSmene;
    }

    public void setDatumSmene(Date datumSmene) {
        this.datumSmene = datumSmene;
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
        final RS other = (RS) obj;
        if (!Objects.equals(this.radnik, other.radnik)) {
            return false;
        }
        if (!Objects.equals(this.smena, other.smena)) {
            return false;
        }
        return Objects.equals(this.datumSmene, other.datumSmene);
    }

    @Override
    public String toString() {
        return "RS{" + "radnik=" + radnik + ", smena=" + smena + ", datumSmene=" + datumSmene + '}';
    }

    @Override
    public String vratiNazivTabele() {
        return "rs";
    }

    @Override
    public String vratiKoloneZaUbacivanje() {
        return "datumSmene,radnik,smena";
    }

    @Override
    public String vratiVrednostiZaUbacivanje() {
        java.sql.Date sqlDatum = new java.sql.Date(datumSmene.getTime());
        return "'"+sqlDatum+"',"+radnik.getIdRadnik()+","+smena.getIdSmena();
    }

    @Override
    public String vratiPrimarniKljuc() {
        java.sql.Date sqlDatum = new java.sql.Date(datumSmene.getTime());
        return "rs.datumSmene="+sqlDatum+" AND rs.radnik="+radnik.getIdRadnik()+ " AND rs.smena=" + smena.getIdSmena();
    }

    @Override
    public String vratiVrednostiZaIzmenu() {
        java.sql.Date sqlDatum = new java.sql.Date(datumSmene.getTime());
        return "datumsmene="+ sqlDatum+ ", radnik=" + radnik.getIdRadnik()+ ", smena=" + smena.getIdSmena();
    }
    
    @Override
    public List<ApstraktniDomenskiObjekat> vratiListu(ResultSet rs) throws Exception {
        List<ApstraktniDomenskiObjekat> lista = new ArrayList<>();
        while(rs.next()){
            int idRadnik = rs.getInt("radnik.idRadnik");
            String imeRadnika = rs.getString("radnik.imeRadnika");
            String prezimeRadnika = rs.getString("radnik.prezimeRadnika");
            int radniStaz = rs.getInt("radnik.radniStaz");
            Radnik r = new Radnik(idRadnik, imeRadnika, prezimeRadnika, radniStaz);
            
            int idSmena = rs.getInt("smena.idSmena");
            String nazivSmene = rs.getString("smena.nazivSmene");
            String lokacijaSmene = rs.getString("smena.lokacijaSmene");
            LocalTime vremePocetka = rs.getTime("smena.vremePocetka").toLocalTime();
            LocalTime vremeZavrsetka = rs.getTime("smena.vremeZavrsetka").toLocalTime();
            int trajanjeSmene = rs.getInt("smena.trajanjeSmene");
            Smena s = new Smena(idSmena, nazivSmene, lokacijaSmene, vremePocetka, vremeZavrsetka, trajanjeSmene);
            
            Date datumSmene = rs.getDate("rs.datumSmene");
            RS rrss = new RS(r, s, datumSmene);
            lista.add(rrss);
            
        }
        return lista;
    }

    @Override
    public ApstraktniDomenskiObjekat vratiObjekatIzRS(ResultSet rs) throws Exception {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public String whereUslov() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public String joinUslov() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

}
