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
public class Materijal implements ApstraktniDomenskiObjekat{
    private int idMaterijal;
    private String nazivMaterijala;
    private double cena;

    public Materijal(int idMaterijal, String nazivMaterijala, double cena) {
        this.idMaterijal = idMaterijal;
        this.nazivMaterijala = nazivMaterijala;
        this.cena = cena;
    }

    public Materijal() {
    }



    public int getIdMaterijal() {
        return idMaterijal;
    }

    public void setIdMaterijal(int idMaterijal) {
        this.idMaterijal = idMaterijal;
    }

    public String getNazivMaterijala() {
        return nazivMaterijala;
    }

    public void setNazivMaterijala(String nazivMaterijala) {
        this.nazivMaterijala = nazivMaterijala;
    }

    public double getCena() {
        return cena;
    }

    public void setCena(double cena) {
        this.cena = cena;
    }

    @Override
    public int hashCode() {
        int hash = 5;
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
        final Materijal other = (Materijal) obj;
        return Objects.equals(this.nazivMaterijala, other.nazivMaterijala);
    }

    @Override
    public String toString() {
        return nazivMaterijala;
    }

    @Override
    public String vratiNazivTabele() {
       return "materijal";
    }

    @Override
    public String vratiKoloneZaUbacivanje() {
        return "nazivMaterijala,cena";
    }

    @Override
    public String vratiVrednostiZaUbacivanje() {
        return "'"+nazivMaterijala+"',"+cena;
    }

    @Override
    public String vratiPrimarniKljuc() {
        return "m.idMaterijal="+idMaterijal;
    }

    @Override
    public String vratiVrednostiZaIzmenu() {
        return "nazivMaterijala='"+nazivMaterijala+"',cena="+cena;
    }
    
    @Override
    public List<ApstraktniDomenskiObjekat> vratiListu(ResultSet rs) throws Exception {
        List<ApstraktniDomenskiObjekat> lista = new ArrayList<>();
        
        while(rs.next()){
            int idMaterijal = rs.getInt("materijal.idMaterijal");
            String nazivMaterijala = rs.getString("materijal.nazivMaterijala");
            int cena = rs.getInt("materijal.cena");
            
            Materijal m = new Materijal(idMaterijal, nazivMaterijala, cena);
            lista.add(m);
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
