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
public class FizickoLice extends Klijent implements ApstraktniDomenskiObjekat{
    private String imeFizickogLica;
    private String prezimeFizickogLica;
    private String adresaFizickogLica;
    private String brojTelefonaFizickogLica;
    private int idKlijent = getIdKlijent();
    

    public FizickoLice() {
    }

    public FizickoLice(String imeFizickogLica, String prezimeFizickogLica, 
            String adresaFizickogLica, String brojTelefonaFizickogLica, 
            int idKlijent, int brojSpecifikacijaDoSad) {
        super(idKlijent, brojSpecifikacijaDoSad);
        this.imeFizickogLica = imeFizickogLica;
        this.prezimeFizickogLica = prezimeFizickogLica;
        this.adresaFizickogLica = adresaFizickogLica;
        this.brojTelefonaFizickogLica = brojTelefonaFizickogLica;
    }

    
    public FizickoLice(String imeFizickogLica, String prezimeFizickogLica, String adresaFizickogLica, String brojTelefonaFizickogLica) {
        this.imeFizickogLica = imeFizickogLica;
        this.prezimeFizickogLica = prezimeFizickogLica;
        this.adresaFizickogLica = adresaFizickogLica;
        this.brojTelefonaFizickogLica = brojTelefonaFizickogLica;
    }

    public String getImeFizickogLica() {
        return imeFizickogLica;
    }

    public void setImeFizickogLica(String imeFizickogLica) {
        this.imeFizickogLica = imeFizickogLica;
    }

    public String getPrezimeFizickogLica() {
        return prezimeFizickogLica;
    }

    public void setPrezimeFizickogLica(String prezimeFizickogLica) {
        this.prezimeFizickogLica = prezimeFizickogLica;
    }

    public String getAdresaFizickogLica() {
        return adresaFizickogLica;
    }

    public void setAdresaFizickogLica(String adresaFizickogLica) {
        this.adresaFizickogLica = adresaFizickogLica;
    }

    public String getBrojTelefonaFizickogLica() {
        return brojTelefonaFizickogLica;
    }

    public void setBrojTelefonaFizickogLica(String brojTelefonaFizickogLica) {
        this.brojTelefonaFizickogLica = brojTelefonaFizickogLica;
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
        final FizickoLice other = (FizickoLice) obj;
        if (!Objects.equals(this.imeFizickogLica, other.imeFizickogLica)) {
            return false;
        }
        return Objects.equals(this.prezimeFizickogLica, other.prezimeFizickogLica);
    }

    @Override
    public String toString() {
        return imeFizickogLica + " " + prezimeFizickogLica;
    }

    @Override
    public String vratiNazivTabele() {
        return "fizickolice";
    }

    @Override
    public String vratiKoloneZaUbacivanje() {
        return "idKlijent,imeFizickogLica,prezimeFizickogLica,adresaFizickogLica,brojTelefonaFizickogLica";
    }

    @Override
    public String vratiPrimarniKljuc() {
        return "fizickolice.idKlijent=" + getIdKlijent();
    }

    @Override
    public String vratiVrednostiZaUbacivanje() {
        return getIdKlijent() + ",'"+imeFizickogLica+"','"+prezimeFizickogLica+"','"+adresaFizickogLica+"','"+brojTelefonaFizickogLica+"'";
    }

    @Override
    public String vratiVrednostiZaIzmenu() {
        return "imeFizickogLica='"+imeFizickogLica+"', prezimeFizickogLica='"+prezimeFizickogLica+"', adresaFizickogLica='"+adresaFizickogLica+"', brojTelefonaFizickogLica='"+brojTelefonaFizickogLica+"'";
    }
    
    @Override
    public List<ApstraktniDomenskiObjekat> vratiListu(ResultSet rs) throws Exception {
        List<ApstraktniDomenskiObjekat> lista = new ArrayList<>();
        while(rs.next()) {
            int idKlijent = rs.getInt("fizickolice.idKlijent");
            String imeFizickogLica = rs.getString("fizickolice.imeFizickogLica");
            String prezimeFizickogLica = rs.getString("fizickolice.prezimeFizickogLica");
            String adresaFizickogLica = rs.getString("fizickolice.adresaFizickogLica");
            String brojTelefonaFizickogLica = rs.getString("fizickolice.brojTelefonaFizickogLica");
            
            FizickoLice fl = new FizickoLice(imeFizickogLica, prezimeFizickogLica, adresaFizickogLica, brojTelefonaFizickogLica, idKlijent, 0);
            lista.add(fl);
        }
        return lista;
    }
    
    @Override
    public ApstraktniDomenskiObjekat vratiObjekatIzRS(ResultSet rs) throws Exception {
        if (rs.next()) {
            int idKlijenta = rs.getInt("idKlijent");
            String ime = rs.getString("imeFizickogLica");
            String prezime = rs.getString("prezimeFizickogLica");
            String adresa = rs.getString("adresaFizickogLica");
            String telefon = rs.getString("brojTelefonaFizickogLica");

            return new FizickoLice(ime, prezime, adresa, telefon, idKlijenta, 0);
        }
        return null;
    }

    @Override
    public String whereUslov() {
        return " WHERE idKlijent= " + getIdKlijent();
    }

    @Override
    public String joinUslov() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }


}
