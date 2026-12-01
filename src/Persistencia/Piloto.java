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
@Table(name = "piloto")
@NamedQueries({
    @NamedQuery(name = "Piloto.findAll", query = "SELECT p FROM Piloto p"),
    @NamedQuery(name = "Piloto.findByCodPiloto", query = "SELECT p FROM Piloto p WHERE p.codPiloto = :codPiloto"),
    @NamedQuery(name = "Piloto.findByNombreP", query = "SELECT p FROM Piloto p WHERE p.nombreP = :nombreP"),
    @NamedQuery(name = "Piloto.findByEmail", query = "SELECT p FROM Piloto p WHERE p.email = :email"),
    @NamedQuery(name = "Piloto.findByHoras", query = "SELECT p FROM Piloto p WHERE p.horas = :horas")})
public class Piloto implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "codPiloto")
    private Integer codPiloto;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 20)
    @Column(name = "nombreP")
    private String nombreP;
    // @Pattern(regexp="[a-z0-9!#$%&'*+/=?^_`{|}~-]+(?:\\.[a-z0-9!#$%&'*+/=?^_`{|}~-]+)*@(?:[a-z0-9](?:[a-z0-9-]*[a-z0-9])?\\.)+[a-z0-9](?:[a-z0-9-]*[a-z0-9])?", message="Invalid email")//if the field contains email address consider using this annotation to enforce field validation
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 50)
    @Column(name = "email")
    private String email;
    @Column(name = "horas")
    private Integer horas;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "codPiloto")
    private Collection<Viaje> viajeCollection;
    @JoinColumn(name = "codBase", referencedColumnName = "codBase")
    @ManyToOne(optional = false)
    private Base codBase;

    public Piloto() {
    }

    public Piloto(Integer codPiloto) {
        this.codPiloto = codPiloto;
    }

    public Piloto(Integer codPiloto, String nombreP, String email) {
        this.codPiloto = codPiloto;
        this.nombreP = nombreP;
        this.email = email;
    }

    public Integer getCodPiloto() {
        return codPiloto;
    }

    public void setCodPiloto(Integer codPiloto) {
        this.codPiloto = codPiloto;
    }

    public String getNombreP() {
        return nombreP;
    }

    public void setNombreP(String nombreP) {
        this.nombreP = nombreP;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Integer getHoras() {
        return horas;
    }

    public void setHoras(Integer horas) {
        this.horas = horas;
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
        hash += (codPiloto != null ? codPiloto.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Piloto)) {
            return false;
        }
        Piloto other = (Piloto) object;
        if ((this.codPiloto == null && other.codPiloto != null) || (this.codPiloto != null && !this.codPiloto.equals(other.codPiloto))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "Piloto[ codPiloto=" + codPiloto + " "+" nombre: "+nombreP+" mail: "+email+" horas: "+horas+" cobase: "+codBase+"]";
    }
    
}
