/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Persistencia;

import java.io.Serializable;
import java.util.Collection;
import java.util.Date;
import javax.persistence.Basic;
import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

/**
 *
 * @author vxhem
 */
@Entity
@Table(name = "vuelo")
@NamedQueries({
    @NamedQuery(name = "Vuelo.findAll", query = "SELECT v FROM Vuelo v"),
    @NamedQuery(name = "Vuelo.findByNumVuelo", query = "SELECT v FROM Vuelo v WHERE v.numVuelo = :numVuelo"),
    @NamedQuery(name = "Vuelo.findByCiuIni", query = "SELECT v FROM Vuelo v WHERE v.ciuIni = :ciuIni"),
    @NamedQuery(name = "Vuelo.findByCiuDes", query = "SELECT v FROM Vuelo v WHERE v.ciuDes = :ciuDes"),
    @NamedQuery(name = "Vuelo.findByHora", query = "SELECT v FROM Vuelo v WHERE v.hora = :hora")})
public class Vuelo implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "numVuelo")
    private Integer numVuelo;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 20)
    @Column(name = "ciuIni")
    private String ciuIni;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 20)
    @Column(name = "ciuDes")
    private String ciuDes;
    @Basic(optional = false)
    @NotNull
    @Column(name = "hora")
    @Temporal(TemporalType.TIME)
    private Date hora;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "vuelo")
    private Collection<Viaje> viajeCollection;

    public Vuelo() {
    }

    public Vuelo(Integer numVuelo) {
        this.numVuelo = numVuelo;
    }

    public Vuelo(Integer numVuelo, String ciuIni, String ciuDes, Date hora) {
        this.numVuelo = numVuelo;
        this.ciuIni = ciuIni;
        this.ciuDes = ciuDes;
        this.hora = hora;
    }

    public Integer getNumVuelo() {
        return numVuelo;
    }

    public void setNumVuelo(Integer numVuelo) {
        this.numVuelo = numVuelo;
    }

    public String getCiuIni() {
        return ciuIni;
    }

    public void setCiuIni(String ciuIni) {
        this.ciuIni = ciuIni;
    }

    public String getCiuDes() {
        return ciuDes;
    }

    public void setCiuDes(String ciuDes) {
        this.ciuDes = ciuDes;
    }

    public Date getHora() {
        return hora;
    }

    public void setHora(Date hora) {
        this.hora = hora;
    }

    public Collection<Viaje> getViajeCollection() {
        return viajeCollection;
    }

    public void setViajeCollection(Collection<Viaje> viajeCollection) {
        this.viajeCollection = viajeCollection;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (numVuelo != null ? numVuelo.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Vuelo)) {
            return false;
        }
        Vuelo other = (Vuelo) object;
        if ((this.numVuelo == null && other.numVuelo != null) || (this.numVuelo != null && !this.numVuelo.equals(other.numVuelo))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "Persistencia.Vuelo[ numVuelo=" + numVuelo + " ]";
    }
    
}
