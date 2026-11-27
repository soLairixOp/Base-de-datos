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
import Persistencia.Base;
import Persistencia.Piloto;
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
public class PilotoJpaController implements Serializable {

    public PilotoJpaController(EntityManagerFactory emf) {
        this.emf = emf;
    }
    public PilotoJpaController() {
        emf = Persistence.createEntityManagerFactory("AereolineaPU");
    }  
    private EntityManagerFactory emf = null;

    public EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    public void create(Piloto piloto) throws PreexistingEntityException, Exception {
        if (piloto.getViajeCollection() == null) {
            piloto.setViajeCollection(new ArrayList<Viaje>());
        }
        EntityManager em = null;
        try {
            em = getEntityManager();
            em.getTransaction().begin();
            Base codBase = piloto.getCodBase();
            if (codBase != null) {
                codBase = em.getReference(codBase.getClass(), codBase.getCodBase());
                piloto.setCodBase(codBase);
            }
            Collection<Viaje> attachedViajeCollection = new ArrayList<Viaje>();
            for (Viaje viajeCollectionViajeToAttach : piloto.getViajeCollection()) {
                viajeCollectionViajeToAttach = em.getReference(viajeCollectionViajeToAttach.getClass(), viajeCollectionViajeToAttach.getViajePK());
                attachedViajeCollection.add(viajeCollectionViajeToAttach);
            }
            piloto.setViajeCollection(attachedViajeCollection);
            em.persist(piloto);
            if (codBase != null) {
                codBase.getPilotoCollection().add(piloto);
                codBase = em.merge(codBase);
            }
            for (Viaje viajeCollectionViaje : piloto.getViajeCollection()) {
                Piloto oldCodPilotoOfViajeCollectionViaje = viajeCollectionViaje.getCodPiloto();
                viajeCollectionViaje.setCodPiloto(piloto);
                viajeCollectionViaje = em.merge(viajeCollectionViaje);
                if (oldCodPilotoOfViajeCollectionViaje != null) {
                    oldCodPilotoOfViajeCollectionViaje.getViajeCollection().remove(viajeCollectionViaje);
                    oldCodPilotoOfViajeCollectionViaje = em.merge(oldCodPilotoOfViajeCollectionViaje);
                }
            }
            em.getTransaction().commit();
        } catch (Exception ex) {
            if (findPiloto(piloto.getCodPiloto()) != null) {
                throw new PreexistingEntityException("Piloto " + piloto + " already exists.", ex);
            }
            throw ex;
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    public void edit(Piloto piloto) throws IllegalOrphanException, NonexistentEntityException, Exception {
        EntityManager em = null;
        try {
            em = getEntityManager();
            em.getTransaction().begin();
            Piloto persistentPiloto = em.find(Piloto.class, piloto.getCodPiloto());
            Base codBaseOld = persistentPiloto.getCodBase();
            Base codBaseNew = piloto.getCodBase();
            Collection<Viaje> viajeCollectionOld = persistentPiloto.getViajeCollection();
            Collection<Viaje> viajeCollectionNew = piloto.getViajeCollection();
            List<String> illegalOrphanMessages = null;
            for (Viaje viajeCollectionOldViaje : viajeCollectionOld) {
                if (!viajeCollectionNew.contains(viajeCollectionOldViaje)) {
                    if (illegalOrphanMessages == null) {
                        illegalOrphanMessages = new ArrayList<String>();
                    }
                    illegalOrphanMessages.add("You must retain Viaje " + viajeCollectionOldViaje + " since its codPiloto field is not nullable.");
                }
            }
            if (illegalOrphanMessages != null) {
                throw new IllegalOrphanException(illegalOrphanMessages);
            }
            if (codBaseNew != null) {
                codBaseNew = em.getReference(codBaseNew.getClass(), codBaseNew.getCodBase());
                piloto.setCodBase(codBaseNew);
            }
            Collection<Viaje> attachedViajeCollectionNew = new ArrayList<Viaje>();
            for (Viaje viajeCollectionNewViajeToAttach : viajeCollectionNew) {
                viajeCollectionNewViajeToAttach = em.getReference(viajeCollectionNewViajeToAttach.getClass(), viajeCollectionNewViajeToAttach.getViajePK());
                attachedViajeCollectionNew.add(viajeCollectionNewViajeToAttach);
            }
            viajeCollectionNew = attachedViajeCollectionNew;
            piloto.setViajeCollection(viajeCollectionNew);
            piloto = em.merge(piloto);
            if (codBaseOld != null && !codBaseOld.equals(codBaseNew)) {
                codBaseOld.getPilotoCollection().remove(piloto);
                codBaseOld = em.merge(codBaseOld);
            }
            if (codBaseNew != null && !codBaseNew.equals(codBaseOld)) {
                codBaseNew.getPilotoCollection().add(piloto);
                codBaseNew = em.merge(codBaseNew);
            }
            for (Viaje viajeCollectionNewViaje : viajeCollectionNew) {
                if (!viajeCollectionOld.contains(viajeCollectionNewViaje)) {
                    Piloto oldCodPilotoOfViajeCollectionNewViaje = viajeCollectionNewViaje.getCodPiloto();
                    viajeCollectionNewViaje.setCodPiloto(piloto);
                    viajeCollectionNewViaje = em.merge(viajeCollectionNewViaje);
                    if (oldCodPilotoOfViajeCollectionNewViaje != null && !oldCodPilotoOfViajeCollectionNewViaje.equals(piloto)) {
                        oldCodPilotoOfViajeCollectionNewViaje.getViajeCollection().remove(viajeCollectionNewViaje);
                        oldCodPilotoOfViajeCollectionNewViaje = em.merge(oldCodPilotoOfViajeCollectionNewViaje);
                    }
                }
            }
            em.getTransaction().commit();
        } catch (Exception ex) {
            String msg = ex.getLocalizedMessage();
            if (msg == null || msg.length() == 0) {
                Integer id = piloto.getCodPiloto();
                if (findPiloto(id) == null) {
                    throw new NonexistentEntityException("The piloto with id " + id + " no longer exists.");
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
            Piloto piloto;
            try {
                piloto = em.getReference(Piloto.class, id);
                piloto.getCodPiloto();
            } catch (EntityNotFoundException enfe) {
                throw new NonexistentEntityException("The piloto with id " + id + " no longer exists.", enfe);
            }
            List<String> illegalOrphanMessages = null;
            Collection<Viaje> viajeCollectionOrphanCheck = piloto.getViajeCollection();
            for (Viaje viajeCollectionOrphanCheckViaje : viajeCollectionOrphanCheck) {
                if (illegalOrphanMessages == null) {
                    illegalOrphanMessages = new ArrayList<String>();
                }
                illegalOrphanMessages.add("This Piloto (" + piloto + ") cannot be destroyed since the Viaje " + viajeCollectionOrphanCheckViaje + " in its viajeCollection field has a non-nullable codPiloto field.");
            }
            if (illegalOrphanMessages != null) {
                throw new IllegalOrphanException(illegalOrphanMessages);
            }
            Base codBase = piloto.getCodBase();
            if (codBase != null) {
                codBase.getPilotoCollection().remove(piloto);
                codBase = em.merge(codBase);
            }
            em.remove(piloto);
            em.getTransaction().commit();
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    public List<Piloto> findPilotoEntities() {
        return findPilotoEntities(true, -1, -1);
    }

    public List<Piloto> findPilotoEntities(int maxResults, int firstResult) {
        return findPilotoEntities(false, maxResults, firstResult);
    }

    private List<Piloto> findPilotoEntities(boolean all, int maxResults, int firstResult) {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            cq.select(cq.from(Piloto.class));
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

    public Piloto findPiloto(Integer id) {
        EntityManager em = getEntityManager();
        try {
            return em.find(Piloto.class, id);
        } finally {
            em.close();
        }
    }

    public int getPilotoCount() {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            Root<Piloto> rt = cq.from(Piloto.class);
            cq.select(em.getCriteriaBuilder().count(rt));
            Query q = em.createQuery(cq);
            return ((Long) q.getSingleResult()).intValue();
        } finally {
            em.close();
        }
    }
    
}
