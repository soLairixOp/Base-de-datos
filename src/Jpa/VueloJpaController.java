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
import Persistencia.Viaje;
import Persistencia.Vuelo;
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
public class VueloJpaController implements Serializable {

    public VueloJpaController(EntityManagerFactory emf) {
        this.emf = emf;
    }
    public VueloJpaController() {
        emf = Persistence.createEntityManagerFactory("AereolineaPU");
    }  
    private EntityManagerFactory emf = null;

    public EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    public void create(Vuelo vuelo) throws PreexistingEntityException, Exception {
        if (vuelo.getViajeCollection() == null) {
            vuelo.setViajeCollection(new ArrayList<Viaje>());
        }
        EntityManager em = null;
        try {
            em = getEntityManager();
            em.getTransaction().begin();
            Collection<Viaje> attachedViajeCollection = new ArrayList<Viaje>();
            for (Viaje viajeCollectionViajeToAttach : vuelo.getViajeCollection()) {
                viajeCollectionViajeToAttach = em.getReference(viajeCollectionViajeToAttach.getClass(), viajeCollectionViajeToAttach.getViajePK());
                attachedViajeCollection.add(viajeCollectionViajeToAttach);
            }
            vuelo.setViajeCollection(attachedViajeCollection);
            em.persist(vuelo);
            for (Viaje viajeCollectionViaje : vuelo.getViajeCollection()) {
                Vuelo oldVueloOfViajeCollectionViaje = viajeCollectionViaje.getVuelo();
                viajeCollectionViaje.setVuelo(vuelo);
                viajeCollectionViaje = em.merge(viajeCollectionViaje);
                if (oldVueloOfViajeCollectionViaje != null) {
                    oldVueloOfViajeCollectionViaje.getViajeCollection().remove(viajeCollectionViaje);
                    oldVueloOfViajeCollectionViaje = em.merge(oldVueloOfViajeCollectionViaje);
                }
            }
            em.getTransaction().commit();
        } catch (Exception ex) {
            if (findVuelo(vuelo.getNumVuelo()) != null) {
                throw new PreexistingEntityException("Vuelo " + vuelo + " already exists.", ex);
            }
            throw ex;
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    public void edit(Vuelo vuelo) throws IllegalOrphanException, NonexistentEntityException, Exception {
        EntityManager em = null;
        try {
            em = getEntityManager();
            em.getTransaction().begin();
            Vuelo persistentVuelo = em.find(Vuelo.class, vuelo.getNumVuelo());
            Collection<Viaje> viajeCollectionOld = persistentVuelo.getViajeCollection();
            Collection<Viaje> viajeCollectionNew = vuelo.getViajeCollection();
            List<String> illegalOrphanMessages = null;
            for (Viaje viajeCollectionOldViaje : viajeCollectionOld) {
                if (!viajeCollectionNew.contains(viajeCollectionOldViaje)) {
                    if (illegalOrphanMessages == null) {
                        illegalOrphanMessages = new ArrayList<String>();
                    }
                    illegalOrphanMessages.add("You must retain Viaje " + viajeCollectionOldViaje + " since its vuelo field is not nullable.");
                }
            }
            if (illegalOrphanMessages != null) {
                throw new IllegalOrphanException(illegalOrphanMessages);
            }
            Collection<Viaje> attachedViajeCollectionNew = new ArrayList<Viaje>();
            for (Viaje viajeCollectionNewViajeToAttach : viajeCollectionNew) {
                viajeCollectionNewViajeToAttach = em.getReference(viajeCollectionNewViajeToAttach.getClass(), viajeCollectionNewViajeToAttach.getViajePK());
                attachedViajeCollectionNew.add(viajeCollectionNewViajeToAttach);
            }
            viajeCollectionNew = attachedViajeCollectionNew;
            vuelo.setViajeCollection(viajeCollectionNew);
            vuelo = em.merge(vuelo);
            for (Viaje viajeCollectionNewViaje : viajeCollectionNew) {
                if (!viajeCollectionOld.contains(viajeCollectionNewViaje)) {
                    Vuelo oldVueloOfViajeCollectionNewViaje = viajeCollectionNewViaje.getVuelo();
                    viajeCollectionNewViaje.setVuelo(vuelo);
                    viajeCollectionNewViaje = em.merge(viajeCollectionNewViaje);
                    if (oldVueloOfViajeCollectionNewViaje != null && !oldVueloOfViajeCollectionNewViaje.equals(vuelo)) {
                        oldVueloOfViajeCollectionNewViaje.getViajeCollection().remove(viajeCollectionNewViaje);
                        oldVueloOfViajeCollectionNewViaje = em.merge(oldVueloOfViajeCollectionNewViaje);
                    }
                }
            }
            em.getTransaction().commit();
        } catch (Exception ex) {
            String msg = ex.getLocalizedMessage();
            if (msg == null || msg.length() == 0) {
                Integer id = vuelo.getNumVuelo();
                if (findVuelo(id) == null) {
                    throw new NonexistentEntityException("The vuelo with id " + id + " no longer exists.");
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
            Vuelo vuelo;
            try {
                vuelo = em.getReference(Vuelo.class, id);
                vuelo.getNumVuelo();
            } catch (EntityNotFoundException enfe) {
                throw new NonexistentEntityException("The vuelo with id " + id + " no longer exists.", enfe);
            }
            List<String> illegalOrphanMessages = null;
            Collection<Viaje> viajeCollectionOrphanCheck = vuelo.getViajeCollection();
            for (Viaje viajeCollectionOrphanCheckViaje : viajeCollectionOrphanCheck) {
                if (illegalOrphanMessages == null) {
                    illegalOrphanMessages = new ArrayList<String>();
                }
                illegalOrphanMessages.add("This Vuelo (" + vuelo + ") cannot be destroyed since the Viaje " + viajeCollectionOrphanCheckViaje + " in its viajeCollection field has a non-nullable vuelo field.");
            }
            if (illegalOrphanMessages != null) {
                throw new IllegalOrphanException(illegalOrphanMessages);
            }
            em.remove(vuelo);
            em.getTransaction().commit();
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    public List<Vuelo> findVueloEntities() {
        return findVueloEntities(true, -1, -1);
    }

    public List<Vuelo> findVueloEntities(int maxResults, int firstResult) {
        return findVueloEntities(false, maxResults, firstResult);
    }

    private List<Vuelo> findVueloEntities(boolean all, int maxResults, int firstResult) {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            cq.select(cq.from(Vuelo.class));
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

    public Vuelo findVuelo(Integer id) {
        EntityManager em = getEntityManager();
        try {
            return em.find(Vuelo.class, id);
        } finally {
            em.close();
        }
    }

    public int getVueloCount() {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            Root<Vuelo> rt = cq.from(Vuelo.class);
            cq.select(em.getCriteriaBuilder().count(rt));
            Query q = em.createQuery(cq);
            return ((Long) q.getSingleResult()).intValue();
        } finally {
            em.close();
        }
    }
    
}
