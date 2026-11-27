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
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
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
@Table(name = "avion")
@NamedQueries({
    @NamedQuery(name = "Avion.findAll", query = "SELECT a FROM Avion a"),
    @NamedQuery(name = "Avion.findByCodAvion", query = "SELECT a FROM Avion a WHERE a.codAvion = :codAvion"),
    @NamedQuery(name = "Avion.findByTipo", query = "SELECT a FROM Avion a WHERE a.tipo = :tipo")})
public class Avion implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "codAvion")
    private Integer codAvion;
    @Size(max = 30)
    @Column(name = "tipo")
    private String tipo;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "codAvion")
    private Collection<Viaje> viajeCollection;
    @JoinColumn(name = "codBase", referencedColumnName = "codBase")
    @ManyToOne(optional = false)
    private Base codBase;

    public Avion() {
    }

    public Avion(Integer codAvion) {
        this.codAvion = codAvion;
    }

    public Integer getCodAvion() {
        return codAvion;
    }

    public void setCodAvion(Integer codAvion) {
        this.codAvion = codAvion;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public Collection<Viaje> getViajeCollection() {
        return viajeCollection;
    }

    public void setViajeCollection(Collection<Viaje> viajeCollection) {
        this.viajeCollection = viajeCollection;
    }

    public Base getCodBase() {
        return codBase;
    }

    public void setCodBase(Base codBase) {
        this.codBase = codBase;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (codAvion != null ? codAvion.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Avion)) {
            return false;
        }
        Avion other = (Avion) object;
        if ((this.codAvion == null && other.codAvion != null) || (this.codAvion != null && !this.codAvion.equals(other.codAvion))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "Persistencia.Avion[ codAvion=" + codAvion + " ]";
    }
    
}
