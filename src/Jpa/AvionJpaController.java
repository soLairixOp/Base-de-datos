/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Jpa;

import Jpa.exceptions.IllegalOrphanException;
import Jpa.exceptions.NonexistentEntityException;
import Jpa.exceptions.PreexistingEntityException;
import Persistencia.Avion;
import java.io.Serializable;
import javax.persistence.Query;
import javax.persistence.EntityNotFoundException;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Root;
import Persistencia.Base;
import Persistencia.Viaje;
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
public class AvionJpaController implements Serializable {

    public AvionJpaController(EntityManagerFactory emf) {
        this.emf = emf;
    }
    public AvionJpaController() {
        emf = Persistence.createEntityManagerFactory("AereolineaPU");
    }    
    private EntityManagerFactory emf = null;

    public EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    public void create(Avion avion) throws PreexistingEntityException, Exception {
        if (avion.getViajeCollection() == null) {
            avion.setViajeCollection(new ArrayList<Viaje>());
        }
        EntityManager em = null;
        try {
            em = getEntityManager();
            em.getTransaction().begin();
            Base codBase = avion.getCodBase();
            if (codBase != null) {
                codBase = em.getReference(codBase.getClass(), codBase.getCodBase());
                avion.setCodBase(codBase);
            }
            Collection<Viaje> attachedViajeCollection = new ArrayList<Viaje>();
            for (Viaje viajeCollectionViajeToAttach : avion.getViajeCollection()) {
                viajeCollectionViajeToAttach = em.getReference(viajeCollectionViajeToAttach.getClass(), viajeCollectionViajeToAttach.getViajePK());
                attachedViajeCollection.add(viajeCollectionViajeToAttach);
            }
            avion.setViajeCollection(attachedViajeCollection);
            em.persist(avion);
            if (codBase != null) {
                codBase.getAvionCollection().add(avion);
                codBase = em.merge(codBase);
            }
            for (Viaje viajeCollectionViaje : avion.getViajeCollection()) {
                Avion oldCodAvionOfViajeCollectionViaje = viajeCollectionViaje.getCodAvion();
                viajeCollectionViaje.setCodAvion(avion);
                viajeCollectionViaje = em.merge(viajeCollectionViaje);
                if (oldCodAvionOfViajeCollectionViaje != null) {
                    oldCodAvionOfViajeCollectionViaje.getViajeCollection().remove(viajeCollectionViaje);
                    oldCodAvionOfViajeCollectionViaje = em.merge(oldCodAvionOfViajeCollectionViaje);
                }
            }
            em.getTransaction().commit();
        } catch (Exception ex) {
            if (findAvion(avion.getCodAvion()) != null) {
                throw new PreexistingEntityException("Avion " + avion + " already exists.", ex);
            }
            throw ex;
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    public void edit(Avion avion) throws IllegalOrphanException, NonexistentEntityException, Exception {
        EntityManager em = null;
        try {
            em = getEntityManager();
            em.getTransaction().begin();
            Avion persistentAvion = em.find(Avion.class, avion.getCodAvion());
            Base codBaseOld = persistentAvion.getCodBase();
            Base codBaseNew = avion.getCodBase();
            Collection<Viaje> viajeCollectionOld = persistentAvion.getViajeCollection();
            Collection<Viaje> viajeCollectionNew = avion.getViajeCollection();
            List<String> illegalOrphanMessages = null;
            for (Viaje viajeCollectionOldViaje : viajeCollectionOld) {
                if (!viajeCollectionNew.contains(viajeCollectionOldViaje)) {
                    if (illegalOrphanMessages == null) {
                        illegalOrphanMessages = new ArrayList<String>();
                    }
                    illegalOrphanMessages.add("You must retain Viaje " + viajeCollectionOldViaje + " since its codAvion field is not nullable.");
                }
            }
            if (illegalOrphanMessages != null) {
                throw new IllegalOrphanException(illegalOrphanMessages);
            }
            if (codBaseNew != null) {
                codBaseNew = em.getReference(codBaseNew.getClass(), codBaseNew.getCodBase());
                avion.setCodBase(codBaseNew);
            }
            Collection<Viaje> attachedViajeCollectionNew = new ArrayList<Viaje>();
            for (Viaje viajeCollectionNewViajeToAttach : viajeCollectionNew) {
                viajeCollectionNewViajeToAttach = em.getReference(viajeCollectionNewViajeToAttach.getClass(), viajeCollectionNewViajeToAttach.getViajePK());
                attachedViajeCollectionNew.add(viajeCollectionNewViajeToAttach);
            }
            viajeCollectionNew = attachedViajeCollectionNew;
            avion.setViajeCollection(viajeCollectionNew);
            avion = em.merge(avion);
            if (codBaseOld != null && !codBaseOld.equals(codBaseNew)) {
                codBaseOld.getAvionCollection().remove(avion);
                codBaseOld = em.merge(codBaseOld);
            }
            if (codBaseNew != null && !codBaseNew.equals(codBaseOld)) {
                codBaseNew.getAvionCollection().add(avion);
                codBaseNew = em.merge(codBaseNew);
            }
            for (Viaje viajeCollectionNewViaje : viajeCollectionNew) {
                if (!viajeCollectionOld.contains(viajeCollectionNewViaje)) {
                    Avion oldCodAvionOfViajeCollectionNewViaje = viajeCollectionNewViaje.getCodAvion();
                    viajeCollectionNewViaje.setCodAvion(avion);
                    viajeCollectionNewViaje = em.merge(viajeCollectionNewViaje);
                    if (oldCodAvionOfViajeCollectionNewViaje != null && !oldCodAvionOfViajeCollectionNewViaje.equals(avion)) {
                        oldCodAvionOfViajeCollectionNewViaje.getViajeCollection().remove(viajeCollectionNewViaje);
                        oldCodAvionOfViajeCollectionNewViaje = em.merge(oldCodAvionOfViajeCollectionNewViaje);
                    }
                }
            }
            em.getTransaction().commit();
        } catch (Exception ex) {
            String msg = ex.getLocalizedMessage();
            if (msg == null || msg.length() == 0) {
                Integer id = avion.getCodAvion();
                if (findAvion(id) == null) {
                    throw new NonexistentEntityException("The avion with id " + id + " no longer exists.");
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
            Avion avion;
            try {
                avion = em.getReference(Avion.class, id);
                avion.getCodAvion();
            } catch (EntityNotFoundException enfe) {
                throw new NonexistentEntityException("The avion with id " + id + " no longer exists.", enfe);
            }
            List<String> illegalOrphanMessages = null;
            Collection<Viaje> viajeCollectionOrphanCheck = avion.getViajeCollection();
            for (Viaje viajeCollectionOrphanCheckViaje : viajeCollectionOrphanCheck) {
                if (illegalOrphanMessages == null) {
                    illegalOrphanMessages = new ArrayList<String>();
                }
                illegalOrphanMessages.add("This Avion (" + avion + ") cannot be destroyed since the Viaje " + viajeCollectionOrphanCheckViaje + " in its viajeCollection field has a non-nullable codAvion field.");
            }
            if (illegalOrphanMessages != null) {
                throw new IllegalOrphanException(illegalOrphanMessages);
            }
            Base codBase = avion.getCodBase();
            if (codBase != null) {
                codBase.getAvionCollection().remove(avion);
                codBase = em.merge(codBase);
            }
            em.remove(avion);
            em.getTransaction().commit();
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    public List<Avion> findAvionEntities() {
        return findAvionEntities(true, -1, -1);
    }

    public List<Avion> findAvionEntities(int maxResults, int firstResult) {
        return findAvionEntities(false, maxResults, firstResult);
    }

    private List<Avion> findAvionEntities(boolean all, int maxResults, int firstResult) {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            cq.select(cq.from(Avion.class));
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

    public Avion findAvion(Integer id) {
        EntityManager em = getEntityManager();
        try {
            return em.find(Avion.class, id);
        } finally {
            em.close();
        }
    }

    public int getAvionCount() {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            Root<Avion> rt = cq.from(Avion.class);
            cq.select(em.getCriteriaBuilder().count(rt));
            Query q = em.createQuery(cq);
            return ((Long) q.getSingleResult()).intValue();
        } finally {
            em.close();
        }
    }
    
}
