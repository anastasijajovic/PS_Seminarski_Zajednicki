/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package domen;

import java.io.Serializable;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 *
 * @author Korisnik
 */
public class PravnoLice extends Klijent implements ApstraktniDomenskiObjekat{
    private String nazivPravnogLica;
    private String adresaPravnogLica;
    private String brojTelefonaPravnogLica;
    private String faksPravnogLica;

    public PravnoLice() {
    }

    public PravnoLice(String nazivPravnogLica, String adresaPravnogLica, 
            String brojTelefonaPravnogLica, String faksPravnogLica, int idKlijent, 
            int brojSpecifikacijaDoSad) {
        super(idKlijent, brojSpecifikacijaDoSad);
        this.nazivPravnogLica = nazivPravnogLica;
        this.adresaPravnogLica = adresaPravnogLica;
        this.brojTelefonaPravnogLica = brojTelefonaPravnogLica;
        this.faksPravnogLica = faksPravnogLica;
    }

    public PravnoLice(String nazivPravnogLica, String adresaPravnogLica, String brojTelefonaPravnogLica, String faksPravnogLica) {
        this.nazivPravnogLica = nazivPravnogLica;
        this.adresaPravnogLica = adresaPravnogLica;
        this.brojTelefonaPravnogLica = brojTelefonaPravnogLica;
        this.faksPravnogLica = faksPravnogLica;
    }

    public String getNazivPravnogLica() {
        return nazivPravnogLica;
    }

    public void setNazivPravnogLica(String nazivPravnogLica) {
        this.nazivPravnogLica = nazivPravnogLica;
    }

    public String getAdresaPravnogLica() {
        return adresaPravnogLica;
    }

    public void setAdresaPravnogLica(String adresaPravnogLica) {
        this.adresaPravnogLica = adresaPravnogLica;
    }

    public String getBrojTelefonaPravnogLica() {
        return brojTelefonaPravnogLica;
    }

    public void setBrojTelefonaPravnogLica(String brojTelefonaPravnogLica) {
        this.brojTelefonaPravnogLica = brojTelefonaPravnogLica;
    }

    public String getFaksPravnogLica() {
        return faksPravnogLica;
    }

    public void setFaksPravnogLica(String faksPravnogLica) {
        this.faksPravnogLica = faksPravnogLica;
    }

    @Override
    public String toString() {
        return nazivPravnogLica;
    }

    @Override
    public int hashCode() {
        int hash = 3;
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
        final PravnoLice other = (PravnoLice) obj;
        return Objects.equals(this.nazivPravnogLica, other.nazivPravnogLica);
    }

    @Override
    public String vratiKoloneZaUbacivanje() {
        return "idKlijent,nazivPravnogLica,adresaPravnogLica,brojTelefonaPravnogLica,faksPravnogLica";
    }

    @Override
    public String vratiNazivTabele() {
        return "pravnolice";
    }

    @Override
    public String vratiPrimarniKljuc() {
        return "pravnolice.idKlijent="+getIdKlijent();
    }

    @Override
    public String vratiVrednostiZaUbacivanje() {
        return getIdKlijent() + ",'"+nazivPravnogLica+"','"+adresaPravnogLica+"','"+brojTelefonaPravnogLica+"','"+faksPravnogLica+"'";

    }

    @Override
    public String vratiVrednostiZaIzmenu() {
        return "nazivPravnogLica='"+nazivPravnogLica+"', adresaPravnogLica='"+adresaPravnogLica+"', brojTelefonaPravnogLica='"+brojTelefonaPravnogLica+"', faksPravnogLica='"+faksPravnogLica+"'";
    }

    @Override
    public List<ApstraktniDomenskiObjekat> vratiListu(ResultSet rs) throws Exception {
        List<ApstraktniDomenskiObjekat> lista = new ArrayList<>();
        while(rs.next()) {
            int idKlijent = rs.getInt("pravnoLice.idKlijent");
            String nazivPravnogLica = rs.getString("pravnoLice.nazivPravnogLica");
            String faksPravnogLica = rs.getString("pravnoLice.faksPravnogLica");
            String adresaPravnogLica = rs.getString("pravnoLice.adresaPravnogLica");
            String brojTelefonaPravnogLica = rs.getString("pravnoLice.brojTelefonaPravnogLica");
            
            PravnoLice pl = new PravnoLice(nazivPravnogLica, adresaPravnogLica, brojTelefonaPravnogLica, faksPravnogLica, idKlijent, 0);
            lista.add(pl);
        }
        return lista;
    }    
    
    @Override
    public ApstraktniDomenskiObjekat vratiObjekatIzRS(ResultSet rs) throws Exception {
        if (rs.next()) {
            int idKlijenta = rs.getInt("idKlijent");
            String naziv = rs.getString("nazivPravnogLica");
            String faks = rs.getString("faksPravnogLica");
            String adresa = rs.getString("adresaPravnogLica");
            String telefon = rs.getString("brojTelefonaPravnogLica");

            return new PravnoLice(naziv, adresa, telefon, faks, idKlijenta, 0);
        }
        return null;
    }

    @Override
    public String joinUslov() {
        return super.joinUslov(); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/OverriddenMethodBody
    }

    @Override
    public String whereUslov() {
         return " WHERE idKlijent= " + getIdKlijent();
    }

    
    
    
}
