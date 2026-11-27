package Persistencia;

import Jpa.ControJpa;
import java.util.ArrayList;
import java.util.List;

public class Control {
    //aqui poner todos los metodos de jpa
    ControJpa contro = new ControJpa();
        
    public void crearBase(Base b){
        try {
            contro.crearBase(b);
        } catch (Exception ex) {
            System.getLogger(Control.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }
    public void idElimBase(int id){
        contro.idElimBase(id);
    }
    public void editBase(Base b){
        contro.editBase(b);
    }
        public Base traerBase(int id) {
    return contro.traerBase(id);
}

public ArrayList<Base> traerListaBases() {
    return contro.traerListaBases();
}
    //Avion
    public void crearAvion(Avion a){
        try {
            contro.crearAvion(a);
        } catch (Exception ex) {
            System.getLogger(Control.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }
    public void idElimAvion(int id){
        contro.idElimAvion(id);
    }
    public void editAvion(Avion a){
        contro.editAvion(a);
    }
public Avion traerAvion(int id) {
    return contro.traerAase(id);
}

public ArrayList<Avion> traerListaAviones() {
    return contro.traerListaAviones();
}
    //Miembro
    public void crearMiembro(Miembro m){
        try {
            contro.crearMiembro(m);
        } catch (Exception ex) {
            System.getLogger(Control.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }
    public void idElimMiembro(int id){
        contro.idElimMiembro(id);
    }
    public void editMiembro(Miembro m){
        contro.editMiembro(m);
    }
    
public Miembro traerMiembro(int id) {
    return contro.traerMiembro(id);
}

public ArrayList<Miembro> traerListaMiembros() {
    return contro.traerListaMiembros();
}
    //Piloto
    public void crearPiloto(Piloto p){
        try {
            contro.crearPiloto(p);
        } catch (Exception ex) {
            System.getLogger(Control.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }
    public void idElimPiloto(int id){
        contro.idElimPiloto(id);
    }
    public void editPiloto(Piloto p){
        contro.editPiloto(p);
    }
    public Piloto traerPiloto(int id) {
    return contro.traerPiloto(id);
}

public ArrayList<Piloto> traerListaPilotos() {
    return contro.traerListaPilotos();
}
    //Tripulacion
    public void crearTripulacion(Tripulacion t){
        try {
            contro.crearTripulacion(t);
        } catch (Exception ex) {
            System.getLogger(Control.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }
    public void idElimTripulacion(TripulacionPK id){
        contro.idElimTripulacion(id);
    }
    public void editTripulacion(Tripulacion t){
        contro.editTripulacion(t);
    }
    public Tripulacion traerTripulacion(TripulacionPK id) {
    return contro.traerTripulacion(id);
}

public ArrayList<Tripulacion> traerListaTripulaciones() {
    return contro.traerListaTripulaciones();
}
    //Viaje
    public void crearViaje(Viaje vi){
        try {
            contro.crearViaje(vi);
        } catch (Exception ex) {
            System.getLogger(Control.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }
    public void idElimViaje(ViajePK id){
        contro.idElimViaje(id);
    }
    public void editViaje(Viaje vi){
        contro.editViaje(vi);
    }
    public Viaje traerViaje(ViajePK id) {
return contro.traerViaje(id);
}
public ArrayList<Viaje> traerListaViajes() {
return contro.traerListaViajes();
}
    
    //Vuelo
    public void crearVuelo(Vuelo vu){
        try {
            contro.crearVuelo(vu);
        } catch (Exception ex) {
            System.getLogger(Control.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }
    public void idElimVuelo(int id){
        contro.idElimVuelo(id);
    }
    public void editVuelo(Vuelo vu){
        contro.editVuelo(vu);
    }
    public Vuelo traerVuelo(int id) {
    return contro.traerVuelo(id);
}

public ArrayList<Vuelo> traerListaVuelos() {
    return contro.traerListaVuelos();
}
}
