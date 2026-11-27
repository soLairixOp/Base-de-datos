package Jpa;

import Jpa.exceptions.IllegalOrphanException;
import Jpa.exceptions.NonexistentEntityException;
import Persistencia.*;
import Persistencia.Base;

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
//wei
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

}
