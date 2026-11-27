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
@Table(name = "base")
@NamedQueries({
    @NamedQuery(name = "Base.findAll", query = "SELECT b FROM Base b ORDER BY b.codBase ASC"),
    @NamedQuery(name = "Base.findByCodBase", query = "SELECT b FROM Base b WHERE b.codBase = :codBase ORDER BY b.codBase ASC"),
    @NamedQuery(name = "Base.findByNombre", query = "SELECT b FROM Base b WHERE b.nombre = :nombre ORDER BY b.codBase ASC")})
public class Base implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "codBase")
    private Integer codBase;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 30)
    @Column(name = "nombre")
    private String nombre;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "codBase")
    private Collection<Avion> avionCollection;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "codBase")
    private Collection<Piloto> pilotoCollection;

    public Base() {
    }

    public Base(Integer codBase) {
        this.codBase = codBase;
    }

    public Base(Integer codBase, String nombre) {
        this.codBase = codBase;
        this.nombre = nombre;
    }

    public Integer getCodBase() {
        return codBase;
    }

    public void setCodBase(Integer codBase) {
        this.codBase = codBase;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Collection<Avion> getAvionCollection() {
        return avionCollection;
    }

    public void setAvionCollection(Collection<Avion> avionCollection) {
        this.avionCollection = avionCollection;
    }

    public Collection<Piloto> getPilotoCollection() {
        return pilotoCollection;
    }

    public void setPilotoCollection(Collection<Piloto> pilotoCollection) {
        this.pilotoCollection = pilotoCollection;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (codBase != null ? codBase.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Base)) {
            return false;
        }
        Base other = (Base) object;
        if ((this.codBase == null && other.codBase != null) || (this.codBase != null && !this.codBase.equals(other.codBase))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "codBase: " + codBase + " nom: "+nombre;
    }
    
}
