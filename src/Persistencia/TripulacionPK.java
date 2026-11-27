/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Persistencia;

import java.io.Serializable;
import java.util.Date;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Embeddable;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.validation.constraints.NotNull;

/**
 *
 * @author vxhem
 */
@Embeddable
public class TripulacionPK implements Serializable {

    @Basic(optional = false)
    @NotNull
    @Column(name = "numVuelo")
    private int numVuelo;
    @Basic(optional = false)
    @NotNull
    @Column(name = "fecha")
    @Temporal(TemporalType.DATE)
    private Date fecha;
    @Basic(optional = false)
    @NotNull
    @Column(name = "codMiembro")
    private int codMiembro;

    public TripulacionPK() {
    }

    public TripulacionPK(int numVuelo, Date fecha, int codMiembro) {
        this.numVuelo = numVuelo;
        this.fecha = fecha;
        this.codMiembro = codMiembro;
    }

    public int getNumVuelo() {
        return numVuelo;
    }

    public void setNumVuelo(int numVuelo) {
        this.numVuelo = numVuelo;
    }

    public Date getFecha() {
        return fecha;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }

    public int getCodMiembro() {
        return codMiembro;
    }

    public void setCodMiembro(int codMiembro) {
        this.codMiembro = codMiembro;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (int) numVuelo;
        hash += (fecha != null ? fecha.hashCode() : 0);
        hash += (int) codMiembro;
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TripulacionPK)) {
            return false;
        }
        TripulacionPK other = (TripulacionPK) object;
        if (this.numVuelo != other.numVuelo) {
            return false;
        }
        if ((this.fecha == null && other.fecha != null) || (this.fecha != null && !this.fecha.equals(other.fecha))) {
            return false;
        }
        if (this.codMiembro != other.codMiembro) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "Persistencia.TripulacionPK[ numVuelo=" + numVuelo + ", fecha=" + fecha + ", codMiembro=" + codMiembro + " ]";
    }
    
}
