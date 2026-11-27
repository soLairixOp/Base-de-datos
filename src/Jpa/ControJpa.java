package Jpa;

import Jpa.exceptions.IllegalOrphanException;
import Jpa.exceptions.NonexistentEntityException;
import Persistencia.*;
import Persistencia.Base;
import java.util.ArrayList;
import java.util.List;

public class ControJpa {
    BaseJpaController Bjpa = new BaseJpaController();
    AvionJpaController Ajpa = new AvionJpaController();
    MiembroJpaController Mjpa = new MiembroJpaController();
    PilotoJpaController Pjpa = new PilotoJpaController();
    TripulacionJpaController Tjpa = new TripulacionJpaController();
    ViajeJpaController Vijpa = new ViajeJpaController();
    VueloJpaController Vujpa = new VueloJpaController();
    

    public void crearBase(Base b) {
        try {
            Bjpa.create(b);
        } catch (Exception ex) {
            System.getLogger(ControJpa.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }

    public void idElimBase(int id) {
        try {
            Bjpa.destroy(id);
        } catch (IllegalOrphanException ex) {
            System.getLogger(ControJpa.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        } catch (NonexistentEntityException ex) {
            System.getLogger(ControJpa.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }


    public void editBase(Base b) {
        try {
            Bjpa.edit(b);
        } catch (NonexistentEntityException ex) {
            System.getLogger(ControJpa.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        } catch (Exception ex) {
            System.getLogger(ControJpa.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }
    public Base traerBase(int id) {
    return Bjpa.findBase(id);
}

public ArrayList<Base> traerListaBases() {

    List<Base> listita = Bjpa.findBaseEntities();
    
    ArrayList<Base> listaBases = new ArrayList<Base>(listita);
     listaBases.sort((a, b) -> a.getCodBase().compareTo(b.getCodBase()));

    return listaBases;
}
//av
    public void crearAvion(Avion a) {
        try {
            Ajpa.create(a);
        } catch (Exception ex) {
            System.getLogger(ControJpa.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }

    public void idElimAvion(int id) {
        try {
            Ajpa.destroy(id);
        } catch (IllegalOrphanException ex) {
            System.getLogger(ControJpa.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        } catch (NonexistentEntityException ex) {
            System.getLogger(ControJpa.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }

    public void editAvion(Avion a) {
        try {
            Ajpa.edit(a);
        } catch (NonexistentEntityException ex) {
            System.getLogger(ControJpa.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        } catch (Exception ex) {
            System.getLogger(ControJpa.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }
        public Avion traerAase(int id) {
    return Ajpa.findAvion(id);
}

public ArrayList<Avion> traerListaAviones() {

    List<Avion> listita = Ajpa.findAvionEntities();
    
    ArrayList<Avion> listaAviones = new ArrayList<Avion>(listita);
     listaAviones.sort((a, b) -> a.getCodAvion().compareTo(b.getCodAvion()));

    return listaAviones;
}
//Miembros
    public void crearMiembro(Miembro m) {
        try {
            Mjpa.create(m);
        } catch (Exception ex) {
            System.getLogger(ControJpa.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
}

    public void idElimMiembro(int id) {
            try {
            Mjpa.destroy(id);
        } catch (IllegalOrphanException ex) {
            System.getLogger(ControJpa.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        } catch (NonexistentEntityException ex) {
            System.getLogger(ControJpa.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }

    public void editMiembro(Miembro m) {
        try {
            Mjpa.edit(m);
        } catch (NonexistentEntityException ex) {
            System.getLogger(ControJpa.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        } catch (Exception ex) {
            System.getLogger(ControJpa.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
}

public Miembro traerMiembro(int id) {
    return Mjpa.findMiembro(id);
}

public ArrayList<Miembro> traerListaMiembros() {
    List<Miembro> listita = Mjpa.findMiembroEntities();

    ArrayList<Miembro> listaMiembros = new ArrayList<>(listita);

    listaMiembros.sort((a, b) ->
        a.getCodMiembro().compareTo(b.getCodMiembro()));

    return listaMiembros;
}
//pilotos
    public void crearPiloto(Piloto p) {
        try {
            Pjpa.create(p);
        } catch (Exception ex) {
            System.getLogger(ControJpa.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
}

    public void idElimPiloto(int id) {
                try {
            Pjpa.destroy(id);
        } catch (IllegalOrphanException ex) {
            System.getLogger(ControJpa.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        } catch (NonexistentEntityException ex) {
            System.getLogger(ControJpa.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }    }

    public void editPiloto(Piloto p) {
        try {
            Pjpa.edit(p);
        } catch (NonexistentEntityException ex) {
            System.getLogger(ControJpa.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        } catch (Exception ex) {
            System.getLogger(ControJpa.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
}

public Piloto traerPiloto(int id) {
    return Pjpa.findPiloto(id);
}

public ArrayList<Piloto> traerListaPilotos() {
    List<Piloto> listita = Pjpa.findPilotoEntities();

    ArrayList<Piloto> listaPilotos = new ArrayList<>(listita);

    listaPilotos.sort((a, b) ->
        a.getCodPiloto().compareTo(b.getCodPiloto()));

    return listaPilotos;
}
//trip
    public void crearTripulacion(Tripulacion t) {
        try {
            Tjpa.create(t);
        } catch (Exception ex) {
            System.getLogger(ControJpa.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }

    public void idElimTripulacion(TripulacionPK id) {
        try {
            Tjpa.destroy(id);
        } catch (NonexistentEntityException ex) {
            System.getLogger(ControJpa.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
       
  }

    public void editTripulacion(Tripulacion t) {
     try {
            Tjpa.edit(t);
        } catch (NonexistentEntityException ex) {
            System.getLogger(ControJpa.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        } catch (Exception ex) {
            System.getLogger(ControJpa.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
}

public Tripulacion traerTripulacion(TripulacionPK id) {
    return Tjpa.findTripulacion(id);
}

public ArrayList<Tripulacion> traerListaTripulaciones() {
    List<Tripulacion> listita = Tjpa.findTripulacionEntities();

    ArrayList<Tripulacion> listaTripulaciones = new ArrayList<>(listita);

    return listaTripulaciones;
}
//viaje
    public void crearViaje(Viaje vi) {
        try {
            Vijpa.create(vi);
        } catch (Exception ex) {
            System.getLogger(ControJpa.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }

    public void idElimViaje(ViajePK id) {
        try {
            Vijpa.destroy(id);
        } catch (IllegalOrphanException ex) {
            System.getLogger(ControJpa.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        } catch (NonexistentEntityException ex) {
            System.getLogger(ControJpa.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }

    public void editViaje(Viaje vi) {
        try {
            Vijpa.edit(vi);
        } catch (NonexistentEntityException ex) {
            System.getLogger(ControJpa.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        } catch (Exception ex) {
            System.getLogger(ControJpa.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
}

public Viaje traerViaje(ViajePK id) {
    return Vijpa.findViaje(id);
}

public ArrayList<Viaje> traerListaViajes() {
    List<Viaje> listita = Vijpa.findViajeEntities();

    ArrayList<Viaje> listaViajes = new ArrayList<>(listita);

    return listaViajes;
}
//vuelo
    public void crearVuelo(Vuelo vu) {
        try {    
            Vujpa.create(vu);
        } catch (Exception ex) {
            System.getLogger(ControJpa.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }
    
    public void idElimVuelo(int id) {
        try {
            Vujpa.destroy(id);
        } catch (IllegalOrphanException ex) {
            System.getLogger(ControJpa.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        } catch (NonexistentEntityException ex) {
            System.getLogger(ControJpa.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }

    public void editVuelo(Vuelo vu) {
        try {
            Vujpa.edit(vu);
        } catch (NonexistentEntityException ex) {
            System.getLogger(ControJpa.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        } catch (Exception ex) {
            System.getLogger(ControJpa.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        
}


public Vuelo traerVuelo(int id) {
    return Vujpa.findVuelo(id);
}

public ArrayList<Vuelo> traerListaVuelos() {
    List<Vuelo> listita = Vujpa.findVueloEntities();

    ArrayList<Vuelo> listaVuelos = new ArrayList<>(listita);

    listaVuelos.sort((a, b) ->
        a.getNumVuelo().compareTo(b.getNumVuelo()));

    return listaVuelos;
}
}
