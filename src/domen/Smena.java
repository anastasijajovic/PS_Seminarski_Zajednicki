/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package domen;

import java.io.Serializable;
import java.security.Timestamp;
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
public class Smena implements ApstraktniDomenskiObjekat{
    private int idSmena;
    private String nazivSmene;
    private String lokacijaSmene;
    private LocalTime vremePocetka;
    private LocalTime vremeZavrsetka;
    private int trajanjeSmene;

    
    public Smena(int idSmena, String nazivSmene, String lokacijaSmene, LocalTime vremePocetka, LocalTime vremeZavrsetka, int trajanjeSmene) {
        this.idSmena = idSmena;
        this.nazivSmene = nazivSmene;
        this.lokacijaSmene = lokacijaSmene;
        this.vremePocetka = vremePocetka;
        this.vremeZavrsetka = vremeZavrsetka;
        this.trajanjeSmene = trajanjeSmene;
    }

    public Smena() {
    }

    

    public int getIdSmena() {
        return idSmena;
    }

    public void setIdSmena(int idSmena) {
        this.idSmena = idSmena;
    }

    public String getNazivSmene() {
        return nazivSmene;
    }

    public void setNazivSmene(String nazivSmene) {
        this.nazivSmene = nazivSmene;
    }

    public String getLokacijaSmene() {
        return lokacijaSmene;
    }

    public void setLokacijaSmene(String lokacijaSmene) {
        this.lokacijaSmene = lokacijaSmene;
    }

    public LocalTime getVremePocetka() {
        return vremePocetka;
    }

    public void setVremePocetka(LocalTime vremePocetka) {
        this.vremePocetka = vremePocetka;
    }

    public LocalTime getVremeZavrsetka() {
        return vremeZavrsetka;
    }

    public void setVremeZavrsetka(LocalTime vremeZavrsetka) {
        this.vremeZavrsetka = vremeZavrsetka;
    }

    public int getTrajanjeSmene() {
        return trajanjeSmene;
    }

    public void setTrajanjeSmene(int trajanjeSmene) {
        this.trajanjeSmene = trajanjeSmene;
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
        final Smena other = (Smena) obj;
        if (!Objects.equals(this.nazivSmene, other.nazivSmene)) {
            return false;
        }
        return Objects.equals(this.lokacijaSmene, other.lokacijaSmene);
    }

    @Override
    public String toString() {
        return nazivSmene;
    }

    @Override
    public String vratiNazivTabele() {
        return "smena";
    }

    @Override
    public String vratiKoloneZaUbacivanje() {
        return "nazivSmene,lokacijaSmene,vremePocetka,vremeZavrsetka,trajanjeSmene";
    }

    @Override
    public String vratiVrednostiZaUbacivanje() {
//        java.sql.Time vremePsql = java.sql.Time.valueOf(vremePocetka);
//        java.sql.Time vremeZsql = java.sql.Time.valueOf(vremeZavrsetka);
        return "'"+nazivSmene+"','"+lokacijaSmene+"','"+vremePocetka+"','"+vremeZavrsetka+"',"+trajanjeSmene;
    }

    @Override
    public String vratiPrimarniKljuc() {
        return "smena.idSmena="+idSmena;
    }

    @Override
    public String vratiVrednostiZaIzmenu() {
//        java.sql.Time vremePsql = java.sql.Time.valueOf(vremePocetka);
//        java.sql.Time vremeZsql = java.sql.Time.valueOf(vremeZavrsetka);
        return "nazivSmene='"+nazivSmene+"', lokacijaSmene='"+lokacijaSmene+"', vremePocetka='"+vremePocetka+"', vremeZavrsetka='" + vremeZavrsetka+"', trajanjeSmene="+ trajanjeSmene;
    }
    
    @Override
    public List<ApstraktniDomenskiObjekat> vratiListu(ResultSet rs) throws Exception {
        List<ApstraktniDomenskiObjekat> lista = new ArrayList<>();
        
        while(rs.next()){
            int idSmena = rs.getInt("smena.idSmena");
            String nazivSmene = rs.getString("smena.nazivSmene");
            String lokacijaSmene = rs.getString("smena.lokacijaSmene");
            LocalTime vremePocetka = rs.getTime("smena.vremePocetka").toLocalTime();
            LocalTime vremeZavrsetka = rs.getTime("smena.vremeZavrsetka").toLocalTime();
            int trajanjeSmene = rs.getInt("smena.trajanjeSmene");
            
            Smena s = new Smena(idSmena, nazivSmene, lokacijaSmene, vremePocetka, vremeZavrsetka, trajanjeSmene);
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
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public String joinUslov() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }


    
    
}
