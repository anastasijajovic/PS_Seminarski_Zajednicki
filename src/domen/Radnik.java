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
public class Radnik implements ApstraktniDomenskiObjekat{
    private int idRadnik;
    private String imeRadnika;
    private String prezimeRadnika;
    private int radniStaz;
    public Radnik(int idRadnik, String imeRadnika, String prezimeRadnika, int radniStaz) {
        this.idRadnik = idRadnik;
        this.imeRadnika = imeRadnika;
        this.prezimeRadnika = prezimeRadnika;
        this.radniStaz = radniStaz;
    }
    public Radnik() {
    }
    @Override
    public String toString() {
        return imeRadnika + " " + prezimeRadnika;
    }
    public int getIdRadnik() {
        return idRadnik;
    }
    public void setIdRadnik(int idRadnik) {
        this.idRadnik = idRadnik;
    }
    public String getImeRadnika() {
        return imeRadnika;
    }
    public void setImeRadnika(String imeRadnika) {
        this.imeRadnika = imeRadnika;
    }
    public String getPrezimeRadnika() {
        return prezimeRadnika;
    }
    public void setPrezimeRadnika(String prezimeRadnika) {
        this.prezimeRadnika = prezimeRadnika;
    }
    public int getRadniStaz() {
        return radniStaz;
    }
    public void setRadniStaz(int radniStaz) {
        this.radniStaz = radniStaz;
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
        final Radnik other = (Radnik) obj;
        if (!Objects.equals(this.imeRadnika, other.imeRadnika)) {
            return false;
        }
        return Objects.equals(this.prezimeRadnika, other.prezimeRadnika);
    }
    @Override
    public String vratiNazivTabele() {
        return "radnik";
    }
    @Override
    public String vratiKoloneZaUbacivanje() {
        return "imeRadnika,prezimeRadnika,radniStaz";
    }
    @Override
    public String vratiVrednostiZaUbacivanje() {
        return "'"+imeRadnika+"','"+prezimeRadnika+"',"+radniStaz;
    }
    @Override
    public String vratiPrimarniKljuc() {
        return "radnik.idRadnik="+idRadnik;
    }
    @Override
    public String vratiVrednostiZaIzmenu() {
        return "imeRadnika='"+imeRadnika+"', prezimeRadnika='" + prezimeRadnika +"', radniStaz="+radniStaz;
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
            lista.add(r);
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
