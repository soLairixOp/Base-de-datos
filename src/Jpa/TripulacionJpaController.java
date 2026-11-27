/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Jpa;

import Jpa.exceptions.NonexistentEntityException;
import Jpa.exceptions.PreexistingEntityException;
import java.io.Serializable;
import javax.persistence.Query;
import javax.persistence.EntityNotFoundException;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Root;
import Persistencia.Miembro;
import Persistencia.Tripulacion;
import Persistencia.TripulacionPK;
import Persistencia.Viaje;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import java.util.List;
import javax.persistence.Persistence;

/**
 *
 * @author vxhem
 */
public class TripulacionJpaController implements Serializable {

    public TripulacionJpaController(EntityManagerFactory emf) {
        this.emf = emf;
    }
    public TripulacionJpaController() {
        emf = Persistence.createEntityManagerFactory("AereolineaPU");
    }  
    private EntityManagerFactory emf = null;

    public EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    public void create(Tripulacion tripulacion) throws PreexistingEntityException, Exception {
        if (tripulacion.getTripulacionPK() == null) {
            tripulacion.setTripulacionPK(new TripulacionPK());
        }
        tripulacion.getTripulacionPK().setFecha(tripulacion.getViaje().getViajePK().getFecha());
        tripulacion.getTripulacionPK().setCodMiembro(tripulacion.getMiembro().getCodMiembro());
        tripulacion.getTripulacionPK().setNumVuelo(tripulacion.getViaje().getViajePK().getNumVuelo());
        EntityManager em = null;
        try {
            em = getEntityManager();
            em.getTransaction().begin();
            Miembro miembro = tripulacion.getMiembro();
            if (miembro != null) {
                miembro = em.getReference(miembro.getClass(), miembro.getCodMiembro());
                tripulacion.setMiembro(miembro);
            }
            Viaje viaje = tripulacion.getViaje();
            if (viaje != null) {
                viaje = em.getReference(viaje.getClass(), viaje.getViajePK());
                tripulacion.setViaje(viaje);
            }
            em.persist(tripulacion);
            if (miembro != null) {
                miembro.getTripulacionCollection().add(tripulacion);
                miembro = em.merge(miembro);
            }
            if (viaje != null) {
                viaje.getTripulacionCollection().add(tripulacion);
                viaje = em.merge(viaje);
            }
            em.getTransaction().commit();
        } catch (Exception ex) {
            if (findTripulacion(tripulacion.getTripulacionPK()) != null) {
                throw new PreexistingEntityException("Tripulacion " + tripulacion + " already exists.", ex);
            }
            throw ex;
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    public void edit(Tripulacion tripulacion) throws NonexistentEntityException, Exception {
        tripulacion.getTripulacionPK().setFecha(tripulacion.getViaje().getViajePK().getFecha());
        tripulacion.getTripulacionPK().setCodMiembro(tripulacion.getMiembro().getCodMiembro());
        tripulacion.getTripulacionPK().setNumVuelo(tripulacion.getViaje().getViajePK().getNumVuelo());
        EntityManager em = null;
        try {
            em = getEntityManager();
            em.getTransaction().begin();
            Tripulacion persistentTripulacion = em.find(Tripulacion.class, tripulacion.getTripulacionPK());
            Miembro miembroOld = persistentTripulacion.getMiembro();
            Miembro miembroNew = tripulacion.getMiembro();
            Viaje viajeOld = persistentTripulacion.getViaje();
            Viaje viajeNew = tripulacion.getViaje();
            if (miembroNew != null) {
                miembroNew = em.getReference(miembroNew.getClass(), miembroNew.getCodMiembro());
                tripulacion.setMiembro(miembroNew);
            }
            if (viajeNew != null) {
                viajeNew = em.getReference(viajeNew.getClass(), viajeNew.getViajePK());
                tripulacion.setViaje(viajeNew);
            }
            tripulacion = em.merge(tripulacion);
            if (miembroOld != null && !miembroOld.equals(miembroNew)) {
                miembroOld.getTripulacionCollection().remove(tripulacion);
                miembroOld = em.merge(miembroOld);
            }
            if (miembroNew != null && !miembroNew.equals(miembroOld)) {
                miembroNew.getTripulacionCollection().add(tripulacion);
                miembroNew = em.merge(miembroNew);
            }
            if (viajeOld != null && !viajeOld.equals(viajeNew)) {
                viajeOld.getTripulacionCollection().remove(tripulacion);
                viajeOld = em.merge(viajeOld);
            }
            if (viajeNew != null && !viajeNew.equals(viajeOld)) {
                viajeNew.getTripulacionCollection().add(tripulacion);
                viajeNew = em.merge(viajeNew);
            }
            em.getTransaction().commit();
        } catch (Exception ex) {
            String msg = ex.getLocalizedMessage();
            if (msg == null || msg.length() == 0) {
                TripulacionPK id = tripulacion.getTripulacionPK();
                if (findTripulacion(id) == null) {
                    throw new NonexistentEntityException("The tripulacion with id " + id + " no longer exists.");
                }
            }
            throw ex;
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    public void destroy(TripulacionPK id) throws NonexistentEntityException {
        EntityManager em = null;
        try {
            em = getEntityManager();
            em.getTransaction().begin();
            Tripulacion tripulacion;
            try {
                tripulacion = em.getReference(Tripulacion.class, id);
                tripulacion.getTripulacionPK();
            } catch (EntityNotFoundException enfe) {
                throw new NonexistentEntityException("The tripulacion with id " + id + " no longer exists.", enfe);
            }
            Miembro miembro = tripulacion.getMiembro();
            if (miembro != null) {
                miembro.getTripulacionCollection().remove(tripulacion);
                miembro = em.merge(miembro);
            }
            Viaje viaje = tripulacion.getViaje();
            if (viaje != null) {
                viaje.getTripulacionCollection().remove(tripulacion);
                viaje = em.merge(viaje);
            }
            em.remove(tripulacion);
            em.getTransaction().commit();
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    public List<Tripulacion> findTripulacionEntities() {
        return findTripulacionEntities(true, -1, -1);
    }

    public List<Tripulacion> findTripulacionEntities(int maxResults, int firstResult) {
        return findTripulacionEntities(false, maxResults, firstResult);
    }

    private List<Tripulacion> findTripulacionEntities(boolean all, int maxResults, int firstResult) {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            cq.select(cq.from(Tripulacion.class));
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

    public Tripulacion findTripulacion(TripulacionPK id) {
        EntityManager em = getEntityManager();
        try {
            return em.find(Tripulacion.class, id);
        } finally {
            em.close();
        }
    }

    public int getTripulacionCount() {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            Root<Tripulacion> rt = cq.from(Tripulacion.class);
            cq.select(em.getCriteriaBuilder().count(rt));
            Query q = em.createQuery(cq);
            return ((Long) q.getSingleResult()).intValue();
        } finally {
            em.close();
        }
    }
    
}
