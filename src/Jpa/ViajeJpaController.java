/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Jpa;

import Jpa.exceptions.IllegalOrphanException;
import Jpa.exceptions.NonexistentEntityException;
import Jpa.exceptions.PreexistingEntityException;
import java.io.Serializable;
import javax.persistence.Query;
import javax.persistence.EntityNotFoundException;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Root;
import Persistencia.Avion;
import Persistencia.Piloto;
import Persistencia.Vuelo;
import Persistencia.Tripulacion;
import Persistencia.Viaje;
import Persistencia.ViajePK;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import javax.persistence.Persistence;

/**
 *
 * @author vxhem
 */
public class ViajeJpaController implements Serializable {

    public ViajeJpaController(EntityManagerFactory emf) {
        this.emf = emf;
    }
    public ViajeJpaController() {
        emf = Persistence.createEntityManagerFactory("AereolineaPU");
    }  
    private EntityManagerFactory emf = null;

    public EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    public void create(Viaje viaje) throws PreexistingEntityException, Exception {
        if (viaje.getViajePK() == null) {
            viaje.setViajePK(new ViajePK());
        }
        if (viaje.getTripulacionCollection() == null) {
            viaje.setTripulacionCollection(new ArrayList<Tripulacion>());
        }
        viaje.getViajePK().setNumVuelo(viaje.getVuelo().getNumVuelo());
        EntityManager em = null;
        try {
            em = getEntityManager();
            em.getTransaction().begin();
            Avion codAvion = viaje.getCodAvion();
            if (codAvion != null) {
                codAvion = em.getReference(codAvion.getClass(), codAvion.getCodAvion());
                viaje.setCodAvion(codAvion);
            }
            Piloto codPiloto = viaje.getCodPiloto();
            if (codPiloto != null) {
                codPiloto = em.getReference(codPiloto.getClass(), codPiloto.getCodPiloto());
                viaje.setCodPiloto(codPiloto);
            }
            Vuelo vuelo = viaje.getVuelo();
            if (vuelo != null) {
                vuelo = em.getReference(vuelo.getClass(), vuelo.getNumVuelo());
                viaje.setVuelo(vuelo);
            }
            Collection<Tripulacion> attachedTripulacionCollection = new ArrayList<Tripulacion>();
            for (Tripulacion tripulacionCollectionTripulacionToAttach : viaje.getTripulacionCollection()) {
                tripulacionCollectionTripulacionToAttach = em.getReference(tripulacionCollectionTripulacionToAttach.getClass(), tripulacionCollectionTripulacionToAttach.getTripulacionPK());
                attachedTripulacionCollection.add(tripulacionCollectionTripulacionToAttach);
            }
            viaje.setTripulacionCollection(attachedTripulacionCollection);
            em.persist(viaje);
            if (codAvion != null) {
                codAvion.getViajeCollection().add(viaje);
                codAvion = em.merge(codAvion);
            }
            if (codPiloto != null) {
                codPiloto.getViajeCollection().add(viaje);
                codPiloto = em.merge(codPiloto);
            }
            if (vuelo != null) {
                vuelo.getViajeCollection().add(viaje);
                vuelo = em.merge(vuelo);
            }
            for (Tripulacion tripulacionCollectionTripulacion : viaje.getTripulacionCollection()) {
                Viaje oldViajeOfTripulacionCollectionTripulacion = tripulacionCollectionTripulacion.getViaje();
                tripulacionCollectionTripulacion.setViaje(viaje);
                tripulacionCollectionTripulacion = em.merge(tripulacionCollectionTripulacion);
                if (oldViajeOfTripulacionCollectionTripulacion != null) {
                    oldViajeOfTripulacionCollectionTripulacion.getTripulacionCollection().remove(tripulacionCollectionTripulacion);
                    oldViajeOfTripulacionCollectionTripulacion = em.merge(oldViajeOfTripulacionCollectionTripulacion);
                }
            }
            em.getTransaction().commit();
        } catch (Exception ex) {
            if (findViaje(viaje.getViajePK()) != null) {
                throw new PreexistingEntityException("Viaje " + viaje + " already exists.", ex);
            }
            throw ex;
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    public void edit(Viaje viaje) throws IllegalOrphanException, NonexistentEntityException, Exception {
        viaje.getViajePK().setNumVuelo(viaje.getVuelo().getNumVuelo());
        EntityManager em = null;
        try {
            em = getEntityManager();
            em.getTransaction().begin();
            Viaje persistentViaje = em.find(Viaje.class, viaje.getViajePK());
            Avion codAvionOld = persistentViaje.getCodAvion();
            Avion codAvionNew = viaje.getCodAvion();
            Piloto codPilotoOld = persistentViaje.getCodPiloto();
            Piloto codPilotoNew = viaje.getCodPiloto();
            Vuelo vueloOld = persistentViaje.getVuelo();
            Vuelo vueloNew = viaje.getVuelo();
            Collection<Tripulacion> tripulacionCollectionOld = persistentViaje.getTripulacionCollection();
            Collection<Tripulacion> tripulacionCollectionNew = viaje.getTripulacionCollection();
            List<String> illegalOrphanMessages = null;
            for (Tripulacion tripulacionCollectionOldTripulacion : tripulacionCollectionOld) {
                if (!tripulacionCollectionNew.contains(tripulacionCollectionOldTripulacion)) {
                    if (illegalOrphanMessages == null) {
                        illegalOrphanMessages = new ArrayList<String>();
                    }
                    illegalOrphanMessages.add("You must retain Tripulacion " + tripulacionCollectionOldTripulacion + " since its viaje field is not nullable.");
                }
            }
            if (illegalOrphanMessages != null) {
                throw new IllegalOrphanException(illegalOrphanMessages);
            }
            if (codAvionNew != null) {
                codAvionNew = em.getReference(codAvionNew.getClass(), codAvionNew.getCodAvion());
                viaje.setCodAvion(codAvionNew);
            }
            if (codPilotoNew != null) {
                codPilotoNew = em.getReference(codPilotoNew.getClass(), codPilotoNew.getCodPiloto());
                viaje.setCodPiloto(codPilotoNew);
            }
            if (vueloNew != null) {
                vueloNew = em.getReference(vueloNew.getClass(), vueloNew.getNumVuelo());
                viaje.setVuelo(vueloNew);
            }
            Collection<Tripulacion> attachedTripulacionCollectionNew = new ArrayList<Tripulacion>();
            for (Tripulacion tripulacionCollectionNewTripulacionToAttach : tripulacionCollectionNew) {
                tripulacionCollectionNewTripulacionToAttach = em.getReference(tripulacionCollectionNewTripulacionToAttach.getClass(), tripulacionCollectionNewTripulacionToAttach.getTripulacionPK());
                attachedTripulacionCollectionNew.add(tripulacionCollectionNewTripulacionToAttach);
            }
            tripulacionCollectionNew = attachedTripulacionCollectionNew;
            viaje.setTripulacionCollection(tripulacionCollectionNew);
            viaje = em.merge(viaje);
            if (codAvionOld != null && !codAvionOld.equals(codAvionNew)) {
                codAvionOld.getViajeCollection().remove(viaje);
                codAvionOld = em.merge(codAvionOld);
            }
            if (codAvionNew != null && !codAvionNew.equals(codAvionOld)) {
                codAvionNew.getViajeCollection().add(viaje);
                codAvionNew = em.merge(codAvionNew);
            }
            if (codPilotoOld != null && !codPilotoOld.equals(codPilotoNew)) {
                codPilotoOld.getViajeCollection().remove(viaje);
                codPilotoOld = em.merge(codPilotoOld);
            }
            if (codPilotoNew != null && !codPilotoNew.equals(codPilotoOld)) {
                codPilotoNew.getViajeCollection().add(viaje);
                codPilotoNew = em.merge(codPilotoNew);
            }
            if (vueloOld != null && !vueloOld.equals(vueloNew)) {
                vueloOld.getViajeCollection().remove(viaje);
                vueloOld = em.merge(vueloOld);
            }
            if (vueloNew != null && !vueloNew.equals(vueloOld)) {
                vueloNew.getViajeCollection().add(viaje);
                vueloNew = em.merge(vueloNew);
            }
            for (Tripulacion tripulacionCollectionNewTripulacion : tripulacionCollectionNew) {
                if (!tripulacionCollectionOld.contains(tripulacionCollectionNewTripulacion)) {
                    Viaje oldViajeOfTripulacionCollectionNewTripulacion = tripulacionCollectionNewTripulacion.getViaje();
                    tripulacionCollectionNewTripulacion.setViaje(viaje);
                    tripulacionCollectionNewTripulacion = em.merge(tripulacionCollectionNewTripulacion);
                    if (oldViajeOfTripulacionCollectionNewTripulacion != null && !oldViajeOfTripulacionCollectionNewTripulacion.equals(viaje)) {
                        oldViajeOfTripulacionCollectionNewTripulacion.getTripulacionCollection().remove(tripulacionCollectionNewTripulacion);
                        oldViajeOfTripulacionCollectionNewTripulacion = em.merge(oldViajeOfTripulacionCollectionNewTripulacion);
                    }
                }
            }
            em.getTransaction().commit();
        } catch (Exception ex) {
            String msg = ex.getLocalizedMessage();
            if (msg == null || msg.length() == 0) {
                ViajePK id = viaje.getViajePK();
                if (findViaje(id) == null) {
                    throw new NonexistentEntityException("The viaje with id " + id + " no longer exists.");
                }
            }
            throw ex;
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    public void destroy(ViajePK id) throws IllegalOrphanException, NonexistentEntityException {
        EntityManager em = null;
        try {
            em = getEntityManager();
            em.getTransaction().begin();
            Viaje viaje;
            try {
                viaje = em.getReference(Viaje.class, id);
                viaje.getViajePK();
            } catch (EntityNotFoundException enfe) {
                throw new NonexistentEntityException("The viaje with id " + id + " no longer exists.", enfe);
            }
            List<String> illegalOrphanMessages = null;
            Collection<Tripulacion> tripulacionCollectionOrphanCheck = viaje.getTripulacionCollection();
            for (Tripulacion tripulacionCollectionOrphanCheckTripulacion : tripulacionCollectionOrphanCheck) {
                if (illegalOrphanMessages == null) {
                    illegalOrphanMessages = new ArrayList<String>();
                }
                illegalOrphanMessages.add("This Viaje (" + viaje + ") cannot be destroyed since the Tripulacion " + tripulacionCollectionOrphanCheckTripulacion + " in its tripulacionCollection field has a non-nullable viaje field.");
            }
            if (illegalOrphanMessages != null) {
                throw new IllegalOrphanException(illegalOrphanMessages);
            }
            Avion codAvion = viaje.getCodAvion();
            if (codAvion != null) {
                codAvion.getViajeCollection().remove(viaje);
                codAvion = em.merge(codAvion);
            }
            Piloto codPiloto = viaje.getCodPiloto();
            if (codPiloto != null) {
                codPiloto.getViajeCollection().remove(viaje);
                codPiloto = em.merge(codPiloto);
            }
            Vuelo vuelo = viaje.getVuelo();
            if (vuelo != null) {
                vuelo.getViajeCollection().remove(viaje);
                vuelo = em.merge(vuelo);
            }
            em.remove(viaje);
            em.getTransaction().commit();
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    public List<Viaje> findViajeEntities() {
        return findViajeEntities(true, -1, -1);
    }

    public List<Viaje> findViajeEntities(int maxResults, int firstResult) {
        return findViajeEntities(false, maxResults, firstResult);
    }

    private List<Viaje> findViajeEntities(boolean all, int maxResults, int firstResult) {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            cq.select(cq.from(Viaje.class));
            Query q = em.createQuery(cq);
            if (!all) {
                q.setMaxResults(maxResults);
                q.setFirstResult(firstResult);
            }
            return q.getResultList();
        } finally {
            em.close();
        }
    }

    public Viaje findViaje(ViajePK id) {
        EntityManager em = getEntityManager();
        try {
            return em.find(Viaje.class, id);
        } finally {
            em.close();
        }
    }

    public int getViajeCount() {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            Root<Viaje> rt = cq.from(Viaje.class);
            cq.select(em.getCriteriaBuilder().count(rt));
            Query q = em.createQuery(cq);
            return ((Long) q.getSingleResult()).intValue();
        } finally {
            em.close();
        }
    }
    
}
