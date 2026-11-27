/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Jpa;

import Jpa.exceptions.IllegalOrphanException;
import Jpa.exceptions.NonexistentEntityException;
import Jpa.exceptions.PreexistingEntityException;
import Persistencia.Miembro;
import java.io.Serializable;
import javax.persistence.Query;
import javax.persistence.EntityNotFoundException;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Root;
import Persistencia.Tripulacion;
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
public class MiembroJpaController implements Serializable {

    public MiembroJpaController(EntityManagerFactory emf) {
        this.emf = emf;
    }
    public MiembroJpaController() {
        emf = Persistence.createEntityManagerFactory("AereolineaPU");
    }  
    private EntityManagerFactory emf = null;

    public EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    public void create(Miembro miembro) throws PreexistingEntityException, Exception {
        if (miembro.getTripulacionCollection() == null) {
            miembro.setTripulacionCollection(new ArrayList<Tripulacion>());
        }
        EntityManager em = null;
        try {
            em = getEntityManager();
            em.getTransaction().begin();
            Collection<Tripulacion> attachedTripulacionCollection = new ArrayList<Tripulacion>();
            for (Tripulacion tripulacionCollectionTripulacionToAttach : miembro.getTripulacionCollection()) {
                tripulacionCollectionTripulacionToAttach = em.getReference(tripulacionCollectionTripulacionToAttach.getClass(), tripulacionCollectionTripulacionToAttach.getTripulacionPK());
                attachedTripulacionCollection.add(tripulacionCollectionTripulacionToAttach);
            }
            miembro.setTripulacionCollection(attachedTripulacionCollection);
            em.persist(miembro);
            for (Tripulacion tripulacionCollectionTripulacion : miembro.getTripulacionCollection()) {
                Miembro oldMiembroOfTripulacionCollectionTripulacion = tripulacionCollectionTripulacion.getMiembro();
                tripulacionCollectionTripulacion.setMiembro(miembro);
                tripulacionCollectionTripulacion = em.merge(tripulacionCollectionTripulacion);
                if (oldMiembroOfTripulacionCollectionTripulacion != null) {
                    oldMiembroOfTripulacionCollectionTripulacion.getTripulacionCollection().remove(tripulacionCollectionTripulacion);
                    oldMiembroOfTripulacionCollectionTripulacion = em.merge(oldMiembroOfTripulacionCollectionTripulacion);
                }
            }
            em.getTransaction().commit();
        } catch (Exception ex) {
            if (findMiembro(miembro.getCodMiembro()) != null) {
                throw new PreexistingEntityException("Miembro " + miembro + " already exists.", ex);
            }
            throw ex;
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    public void edit(Miembro miembro) throws IllegalOrphanException, NonexistentEntityException, Exception {
        EntityManager em = null;
        try {
            em = getEntityManager();
            em.getTransaction().begin();
            Miembro persistentMiembro = em.find(Miembro.class, miembro.getCodMiembro());
            Collection<Tripulacion> tripulacionCollectionOld = persistentMiembro.getTripulacionCollection();
            Collection<Tripulacion> tripulacionCollectionNew = miembro.getTripulacionCollection();
            List<String> illegalOrphanMessages = null;
            for (Tripulacion tripulacionCollectionOldTripulacion : tripulacionCollectionOld) {
                if (!tripulacionCollectionNew.contains(tripulacionCollectionOldTripulacion)) {
                    if (illegalOrphanMessages == null) {
                        illegalOrphanMessages = new ArrayList<String>();
                    }
                    illegalOrphanMessages.add("You must retain Tripulacion " + tripulacionCollectionOldTripulacion + " since its miembro field is not nullable.");
                }
            }
            if (illegalOrphanMessages != null) {
                throw new IllegalOrphanException(illegalOrphanMessages);
            }
            Collection<Tripulacion> attachedTripulacionCollectionNew = new ArrayList<Tripulacion>();
            for (Tripulacion tripulacionCollectionNewTripulacionToAttach : tripulacionCollectionNew) {
                tripulacionCollectionNewTripulacionToAttach = em.getReference(tripulacionCollectionNewTripulacionToAttach.getClass(), tripulacionCollectionNewTripulacionToAttach.getTripulacionPK());
                attachedTripulacionCollectionNew.add(tripulacionCollectionNewTripulacionToAttach);
            }
            tripulacionCollectionNew = attachedTripulacionCollectionNew;
            miembro.setTripulacionCollection(tripulacionCollectionNew);
            miembro = em.merge(miembro);
            for (Tripulacion tripulacionCollectionNewTripulacion : tripulacionCollectionNew) {
                if (!tripulacionCollectionOld.contains(tripulacionCollectionNewTripulacion)) {
                    Miembro oldMiembroOfTripulacionCollectionNewTripulacion = tripulacionCollectionNewTripulacion.getMiembro();
                    tripulacionCollectionNewTripulacion.setMiembro(miembro);
                    tripulacionCollectionNewTripulacion = em.merge(tripulacionCollectionNewTripulacion);
                    if (oldMiembroOfTripulacionCollectionNewTripulacion != null && !oldMiembroOfTripulacionCollectionNewTripulacion.equals(miembro)) {
                        oldMiembroOfTripulacionCollectionNewTripulacion.getTripulacionCollection().remove(tripulacionCollectionNewTripulacion);
                        oldMiembroOfTripulacionCollectionNewTripulacion = em.merge(oldMiembroOfTripulacionCollectionNewTripulacion);
                    }
                }
            }
            em.getTransaction().commit();
        } catch (Exception ex) {
            String msg = ex.getLocalizedMessage();
            if (msg == null || msg.length() == 0) {
                Integer id = miembro.getCodMiembro();
                if (findMiembro(id) == null) {
                    throw new NonexistentEntityException("The miembro with id " + id + " no longer exists.");
                }
            }
            throw ex;
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    public void destroy(Integer id) throws IllegalOrphanException, NonexistentEntityException {
        EntityManager em = null;
        try {
            em = getEntityManager();
            em.getTransaction().begin();
            Miembro miembro;
            try {
                miembro = em.getReference(Miembro.class, id);
                miembro.getCodMiembro();
            } catch (EntityNotFoundException enfe) {
                throw new NonexistentEntityException("The miembro with id " + id + " no longer exists.", enfe);
            }
            List<String> illegalOrphanMessages = null;
            Collection<Tripulacion> tripulacionCollectionOrphanCheck = miembro.getTripulacionCollection();
            for (Tripulacion tripulacionCollectionOrphanCheckTripulacion : tripulacionCollectionOrphanCheck) {
                if (illegalOrphanMessages == null) {
                    illegalOrphanMessages = new ArrayList<String>();
                }
                illegalOrphanMessages.add("This Miembro (" + miembro + ") cannot be destroyed since the Tripulacion " + tripulacionCollectionOrphanCheckTripulacion + " in its tripulacionCollection field has a non-nullable miembro field.");
            }
            if (illegalOrphanMessages != null) {
                throw new IllegalOrphanException(illegalOrphanMessages);
            }
            em.remove(miembro);
            em.getTransaction().commit();
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    public List<Miembro> findMiembroEntities() {
        return findMiembroEntities(true, -1, -1);
    }

    public List<Miembro> findMiembroEntities(int maxResults, int firstResult) {
        return findMiembroEntities(false, maxResults, firstResult);
    }

    private List<Miembro> findMiembroEntities(boolean all, int maxResults, int firstResult) {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            cq.select(cq.from(Miembro.class));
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

    public Miembro findMiembro(Integer id) {
        EntityManager em = getEntityManager();
        try {
            return em.find(Miembro.class, id);
        } finally {
            em.close();
        }
    }

    public int getMiembroCount() {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            Root<Miembro> rt = cq.from(Miembro.class);
            cq.select(em.getCriteriaBuilder().count(rt));
            Query q = em.createQuery(cq);
            return ((Long) q.getSingleResult()).intValue();
        } finally {
            em.close();
        }
    }
    
}
