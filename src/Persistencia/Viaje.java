/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Persistencia;

import java.io.Serializable;
import java.util.Collection;
import java.util.Date;
import javax.persistence.CascadeType;
import javax.persistence.EmbeddedId;
import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.OneToMany;
import javax.persistence.Table;

/**
 *
 * @author vxhem
 */
@Entity
@Table(name = "viaje")
@NamedQueries({
    @NamedQuery(name = "Viaje.findAll", query = "SELECT v FROM Viaje v"),
    @NamedQuery(name = "Viaje.findByNumVuelo", query = "SELECT v FROM Viaje v WHERE v.viajePK.numVuelo = :numVuelo"),
    @NamedQuery(name = "Viaje.findByFecha", query = "SELECT v FROM Viaje v WHERE v.viajePK.fecha = :fecha")})
public class Viaje implements Serializable {

    private static final long serialVersionUID = 1L;
    @EmbeddedId
    protected ViajePK viajePK;
    @JoinColumn(name = "codAvion", referencedColumnName = "codAvion")
    @ManyToOne(optional = false)
    private Avion codAvion;
    @JoinColumn(name = "codPiloto", referencedColumnName = "codPiloto")
    @ManyToOne(optional = false)
    private Piloto codPiloto;
    @JoinColumn(name = "numVuelo", referencedColumnName = "numVuelo", insertable = false, updatable = false)
    @ManyToOne(optional = false)
    private Vuelo vuelo;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "viaje")
    private Collection<Tripulacion> tripulacionCollection;

    public Viaje() {
    }

    public Viaje(ViajePK viajePK) {
        this.viajePK = viajePK;
    }

    public Viaje(int numVuelo, Date fecha) {
        this.viajePK = new ViajePK(numVuelo, fecha);
    }

    public ViajePK getViajePK() {
        return viajePK;
    }

    public void setViajePK(ViajePK viajePK) {
        this.viajePK = viajePK;
    }

    public Avion getCodAvion() {
        return codAvion;
    }

    public void setCodAvion(Avion codAvion) {
        this.codAvion = codAvion;
    }

    public Piloto getCodPiloto() {
        return codPiloto;
    }

    public void setCodPiloto(Piloto codPiloto) {
        this.codPiloto = codPiloto;
    }

    public Vuelo getVuelo() {
        return vuelo;
    }

    public void setVuelo(Vuelo vuelo) {
        this.vuelo = vuelo;
    }

    public Collection<Tripulacion> getTripulacionCollection() {
        return tripulacionCollection;
    }

    public void setTripulacionCollection(Collection<Tripulacion> tripulacionCollection) {
        this.tripulacionCollection = tripulacionCollection;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (viajePK != null ? viajePK.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Viaje)) {
            return false;
        }
        Viaje other = (Viaje) object;
        if ((this.viajePK == null && other.viajePK != null) || (this.viajePK != null && !this.viajePK.equals(other.viajePK))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "Persistencia.Viaje[ viajePK=" + viajePK + " ]";
    }
    
}
