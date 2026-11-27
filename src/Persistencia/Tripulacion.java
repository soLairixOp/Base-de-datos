/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Persistencia;

import java.io.Serializable;
import java.util.Date;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.EmbeddedId;
import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.JoinColumns;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;

/**
 *
 * @author vxhem
 */
@Entity
@Table(name = "tripulacion")
@NamedQueries({
    @NamedQuery(name = "Tripulacion.findAll", query = "SELECT t FROM Tripulacion t"),
    @NamedQuery(name = "Tripulacion.findByNumVuelo", query = "SELECT t FROM Tripulacion t WHERE t.tripulacionPK.numVuelo = :numVuelo"),
    @NamedQuery(name = "Tripulacion.findByFecha", query = "SELECT t FROM Tripulacion t WHERE t.tripulacionPK.fecha = :fecha"),
    @NamedQuery(name = "Tripulacion.findByCodMiembro", query = "SELECT t FROM Tripulacion t WHERE t.tripulacionPK.codMiembro = :codMiembro"),
    @NamedQuery(name = "Tripulacion.findByTel", query = "SELECT t FROM Tripulacion t WHERE t.tel = :tel")})
public class Tripulacion implements Serializable {

    private static final long serialVersionUID = 1L;
    @EmbeddedId
    protected TripulacionPK tripulacionPK;
    @Basic(optional = false)
    @NotNull
    @Column(name = "Tel")
    private long tel;
    @JoinColumn(name = "codMiembro", referencedColumnName = "codMiembro", insertable = false, updatable = false)
    @ManyToOne(optional = false)
    private Miembro miembro;
    @JoinColumns({
        @JoinColumn(name = "numVuelo", referencedColumnName = "numVuelo", insertable = false, updatable = false),
        @JoinColumn(name = "fecha", referencedColumnName = "fecha", insertable = false, updatable = false)})
    @ManyToOne(optional = false)
    private Viaje viaje;

    public Tripulacion() {
    }

    public Tripulacion(TripulacionPK tripulacionPK) {
        this.tripulacionPK = tripulacionPK;
    }

    public Tripulacion(TripulacionPK tripulacionPK, long tel) {
        this.tripulacionPK = tripulacionPK;
        this.tel = tel;
    }

    public Tripulacion(int numVuelo, Date fecha, int codMiembro) {
        this.tripulacionPK = new TripulacionPK(numVuelo, fecha, codMiembro);
    }

    public TripulacionPK getTripulacionPK() {
        return tripulacionPK;
    }

    public void setTripulacionPK(TripulacionPK tripulacionPK) {
        this.tripulacionPK = tripulacionPK;
    }

    public long getTel() {
        return tel;
    }

    public void setTel(long tel) {
        this.tel = tel;
    }

    public Miembro getMiembro() {
        return miembro;
    }

    public void setMiembro(Miembro miembro) {
        this.miembro = miembro;
    }

    public Viaje getViaje() {
        return viaje;
    }

    public void setViaje(Viaje viaje) {
        this.viaje = viaje;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (tripulacionPK != null ? tripulacionPK.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Tripulacion)) {
            return false;
        }
        Tripulacion other = (Tripulacion) object;
        if ((this.tripulacionPK == null && other.tripulacionPK != null) || (this.tripulacionPK != null && !this.tripulacionPK.equals(other.tripulacionPK))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "Persistencia.Tripulacion[ tripulacionPK=" + tripulacionPK + " ]";
    }
    
}
