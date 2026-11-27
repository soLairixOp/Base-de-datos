/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Persistencia;

import java.io.Serializable;
import java.util.Collection;
import javax.persistence.Basic;
import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

/**
 *
 * @author vxhem
 */
@Entity
@Table(name = "miembro")
@NamedQueries({
    @NamedQuery(name = "Miembro.findAll", query = "SELECT m FROM Miembro m"),
    @NamedQuery(name = "Miembro.findByCodMiembro", query = "SELECT m FROM Miembro m WHERE m.codMiembro = :codMiembro"),
    @NamedQuery(name = "Miembro.findByNombreM", query = "SELECT m FROM Miembro m WHERE m.nombreM = :nombreM")})
public class Miembro implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "codMiembro")
    private Integer codMiembro;
    @Size(max = 20)
    @Column(name = "nombreM")
    private String nombreM;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "miembro")
    private Collection<Tripulacion> tripulacionCollection;

    public Miembro() {
    }

    public Miembro(Integer codMiembro) {
        this.codMiembro = codMiembro;
    }

    public Integer getCodMiembro() {
        return codMiembro;
    }

    public void setCodMiembro(Integer codMiembro) {
        this.codMiembro = codMiembro;
    }

    public String getNombreM() {
        return nombreM;
    }

    public void setNombreM(String nombreM) {
        this.nombreM = nombreM;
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
        hash += (codMiembro != null ? codMiembro.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Miembro)) {
            return false;
        }
        Miembro other = (Miembro) object;
        if ((this.codMiembro == null && other.codMiembro != null) || (this.codMiembro != null && !this.codMiembro.equals(other.codMiembro))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "Persistencia.Miembro[ codMiembro=" + codMiembro + " ]";
    }
    
}
