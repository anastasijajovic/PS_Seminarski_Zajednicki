/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package domen;

import java.io.Serializable;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Korisnik
 */
public class Klijent implements ApstraktniDomenskiObjekat{
    int idKlijent;
    private int brojSpecifikacijaDoSad;

    public Klijent() {
    }

    public Klijent(int idKlijent, int brojSpecifikacijaDoSad) {
        this.idKlijent = idKlijent;
        this.brojSpecifikacijaDoSad = brojSpecifikacijaDoSad;
    }

    public int getIdKlijent() {
        return idKlijent;
    }

    public void setIdKlijent(int idKlijent) {
        this.idKlijent = idKlijent;
    }

    public int getBrojSpecifikacijaDoSad() {
        return brojSpecifikacijaDoSad;
    }

    public void setBrojSpecifikacijaDoSad(int brojSpecifikacijaDoSad) {
        this.brojSpecifikacijaDoSad = brojSpecifikacijaDoSad;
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
        final Klijent other = (Klijent) obj;
        return this.idKlijent == other.idKlijent;
    }

    @Override
    public String toString() {
        return "Klijent{" + "idKlijenta=" + idKlijent + ", brojSpecifikacijaDoSad=" + brojSpecifikacijaDoSad + '}';
    }

    @Override
    public String vratiNazivTabele() {
        return "klijent";
    }

    @Override
    public String vratiKoloneZaUbacivanje() {
        return "brojSpecifikacijaDoSad";
    }

    @Override
    public String vratiVrednostiZaUbacivanje() {
        return brojSpecifikacijaDoSad+"";
    }

    @Override
    public String vratiPrimarniKljuc() {
        return "klijent.idKlijent="+idKlijent;
    }

    @Override
    public String vratiVrednostiZaIzmenu() {
        return "brojSpecifikacijaDoSad="+brojSpecifikacijaDoSad;
    }
    
    @Override
    public List<ApstraktniDomenskiObjekat> vratiListu(ResultSet rs) throws Exception {
        List<ApstraktniDomenskiObjekat> lista = new ArrayList<>();
        
        while(rs.next()){
            int idKlijent = rs.getInt("klijent.idKlijent");
            int brojSpecifikacijaDoSad = rs.getInt("klijent.brojSpecifikacijaDoSad");
            
            Klijent k = new Klijent(idKlijent, brojSpecifikacijaDoSad);
            lista.add(k);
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
