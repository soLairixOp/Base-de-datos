package Persistencia;

import Jpa.ControJpa;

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
}
