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
import Persistencia.Base;
import java.util.ArrayList;
import java.util.Collection;
import Persistencia.Piloto;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import java.util.List;
import javax.persistence.Persistence;

/**
 *
 * @author vxhem
 */
public class BaseJpaController implements Serializable {

    public BaseJpaController(EntityManagerFactory emf) {
        this.emf = emf;
    }
    public BaseJpaController() {
        emf = Persistence.createEntityManagerFactory("AereolineaPU");
    }    
    private EntityManagerFactory emf = null;

    public EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    public void create(Base base) throws PreexistingEntityException, Exception {
        if (base.getAvionCollection() == null) {
            base.setAvionCollection(new ArrayList<Avion>());
        }
        if (base.getPilotoCollection() == null) {
            base.setPilotoCollection(new ArrayList<Piloto>());
        }
        EntityManager em = null;
        try {
            em = getEntityManager();
            em.getTransaction().begin();
            Collection<Avion> attachedAvionCollection = new ArrayList<Avion>();
            for (Avion avionCollectionAvionToAttach : base.getAvionCollection()) {
                avionCollectionAvionToAttach = em.getReference(avionCollectionAvionToAttach.getClass(), avionCollectionAvionToAttach.getCodAvion());
                attachedAvionCollection.add(avionCollectionAvionToAttach);
            }
            base.setAvionCollection(attachedAvionCollection);
            Collection<Piloto> attachedPilotoCollection = new ArrayList<Piloto>();
            for (Piloto pilotoCollectionPilotoToAttach : base.getPilotoCollection()) {
                pilotoCollectionPilotoToAttach = em.getReference(pilotoCollectionPilotoToAttach.getClass(), pilotoCollectionPilotoToAttach.getCodPiloto());
                attachedPilotoCollection.add(pilotoCollectionPilotoToAttach);
            }
            base.setPilotoCollection(attachedPilotoCollection);
            em.persist(base);
            for (Avion avionCollectionAvion : base.getAvionCollection()) {
                Base oldCodBaseOfAvionCollectionAvion = avionCollectionAvion.getCodBase();
                avionCollectionAvion.setCodBase(base);
                avionCollectionAvion = em.merge(avionCollectionAvion);
                if (oldCodBaseOfAvionCollectionAvion != null) {
                    oldCodBaseOfAvionCollectionAvion.getAvionCollection().remove(avionCollectionAvion);
                    oldCodBaseOfAvionCollectionAvion = em.merge(oldCodBaseOfAvionCollectionAvion);
                }
            }
            for (Piloto pilotoCollectionPiloto : base.getPilotoCollection()) {
                Base oldCodBaseOfPilotoCollectionPiloto = pilotoCollectionPiloto.getCodBase();
                pilotoCollectionPiloto.setCodBase(base);
                pilotoCollectionPiloto = em.merge(pilotoCollectionPiloto);
                if (oldCodBaseOfPilotoCollectionPiloto != null) {
                    oldCodBaseOfPilotoCollectionPiloto.getPilotoCollection().remove(pilotoCollectionPiloto);
                    oldCodBaseOfPilotoCollectionPiloto = em.merge(oldCodBaseOfPilotoCollectionPiloto);
                }
            }
            em.getTransaction().commit();
        } catch (Exception ex) {
            if (findBase(base.getCodBase()) != null) {
                throw new PreexistingEntityException("Base " + base + " already exists.", ex);
            }
            throw ex;
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    public void edit(Base base) throws IllegalOrphanException, NonexistentEntityException, Exception {
        EntityManager em = null;
        try {
            em = getEntityManager();
            em.getTransaction().begin();
            Base persistentBase = em.find(Base.class, base.getCodBase());
            Collection<Avion> avionCollectionOld = persistentBase.getAvionCollection();
            Collection<Avion> avionCollectionNew = base.getAvionCollection();
            Collection<Piloto> pilotoCollectionOld = persistentBase.getPilotoCollection();
            Collection<Piloto> pilotoCollectionNew = base.getPilotoCollection();
            List<String> illegalOrphanMessages = null;
            for (Avion avionCollectionOldAvion : avionCollectionOld) {
                if (!avionCollectionNew.contains(avionCollectionOldAvion)) {
                    if (illegalOrphanMessages == null) {
                        illegalOrphanMessages = new ArrayList<String>();
                    }
                    illegalOrphanMessages.add("You must retain Avion " + avionCollectionOldAvion + " since its codBase field is not nullable.");
                }
            }
            for (Piloto pilotoCollectionOldPiloto : pilotoCollectionOld) {
                if (!pilotoCollectionNew.contains(pilotoCollectionOldPiloto)) {
                    if (illegalOrphanMessages == null) {
                        illegalOrphanMessages = new ArrayList<String>();
                    }
                    illegalOrphanMessages.add("You must retain Piloto " + pilotoCollectionOldPiloto + " since its codBase field is not nullable.");
                }
            }
            if (illegalOrphanMessages != null) {
                throw new IllegalOrphanException(illegalOrphanMessages);
            }
            Collection<Avion> attachedAvionCollectionNew = new ArrayList<Avion>();
            for (Avion avionCollectionNewAvionToAttach : avionCollectionNew) {
                avionCollectionNewAvionToAttach = em.getReference(avionCollectionNewAvionToAttach.getClass(), avionCollectionNewAvionToAttach.getCodAvion());
                attachedAvionCollectionNew.add(avionCollectionNewAvionToAttach);
            }
            avionCollectionNew = attachedAvionCollectionNew;
            base.setAvionCollection(avionCollectionNew);
            Collection<Piloto> attachedPilotoCollectionNew = new ArrayList<Piloto>();
            for (Piloto pilotoCollectionNewPilotoToAttach : pilotoCollectionNew) {
                pilotoCollectionNewPilotoToAttach = em.getReference(pilotoCollectionNewPilotoToAttach.getClass(), pilotoCollectionNewPilotoToAttach.getCodPiloto());
                attachedPilotoCollectionNew.add(pilotoCollectionNewPilotoToAttach);
            }
            pilotoCollectionNew = attachedPilotoCollectionNew;
            base.setPilotoCollection(pilotoCollectionNew);
            base = em.merge(base);
            for (Avion avionCollectionNewAvion : avionCollectionNew) {
                if (!avionCollectionOld.contains(avionCollectionNewAvion)) {
                    Base oldCodBaseOfAvionCollectionNewAvion = avionCollectionNewAvion.getCodBase();
                    avionCollectionNewAvion.setCodBase(base);
                    avionCollectionNewAvion = em.merge(avionCollectionNewAvion);
                    if (oldCodBaseOfAvionCollectionNewAvion != null && !oldCodBaseOfAvionCollectionNewAvion.equals(base)) {
                        oldCodBaseOfAvionCollectionNewAvion.getAvionCollection().remove(avionCollectionNewAvion);
                        oldCodBaseOfAvionCollectionNewAvion = em.merge(oldCodBaseOfAvionCollectionNewAvion);
                    }
                }
            }
            for (Piloto pilotoCollectionNewPiloto : pilotoCollectionNew) {
                if (!pilotoCollectionOld.contains(pilotoCollectionNewPiloto)) {
                    Base oldCodBaseOfPilotoCollectionNewPiloto = pilotoCollectionNewPiloto.getCodBase();
                    pilotoCollectionNewPiloto.setCodBase(base);
                    pilotoCollectionNewPiloto = em.merge(pilotoCollectionNewPiloto);
                    if (oldCodBaseOfPilotoCollectionNewPiloto != null && !oldCodBaseOfPilotoCollectionNewPiloto.equals(base)) {
                        oldCodBaseOfPilotoCollectionNewPiloto.getPilotoCollection().remove(pilotoCollectionNewPiloto);
                        oldCodBaseOfPilotoCollectionNewPiloto = em.merge(oldCodBaseOfPilotoCollectionNewPiloto);
                    }
                }
            }
            em.getTransaction().commit();
        } catch (Exception ex) {
            String msg = ex.getLocalizedMessage();
            if (msg == null || msg.length() == 0) {
                Integer id = base.getCodBase();
                if (findBase(id) == null) {
                    throw new NonexistentEntityException("The base with id " + id + " no longer exists.");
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
            Base base;
            try {
                base = em.getReference(Base.class, id);
                base.getCodBase();
            } catch (EntityNotFoundException enfe) {
                throw new NonexistentEntityException("The base with id " + id + " no longer exists.", enfe);
            }
            List<String> illegalOrphanMessages = null;
            Collection<Avion> avionCollectionOrphanCheck = base.getAvionCollection();
            for (Avion avionCollectionOrphanCheckAvion : avionCollectionOrphanCheck) {
                if (illegalOrphanMessages == null) {
                    illegalOrphanMessages = new ArrayList<String>();
                }
                illegalOrphanMessages.add("This Base (" + base + ") cannot be destroyed since the Avion " + avionCollectionOrphanCheckAvion + " in its avionCollection field has a non-nullable codBase field.");
            }
            Collection<Piloto> pilotoCollectionOrphanCheck = base.getPilotoCollection();
            for (Piloto pilotoCollectionOrphanCheckPiloto : pilotoCollectionOrphanCheck) {
                if (illegalOrphanMessages == null) {
                    illegalOrphanMessages = new ArrayList<String>();
                }
                illegalOrphanMessages.add("This Base (" + base + ") cannot be destroyed since the Piloto " + pilotoCollectionOrphanCheckPiloto + " in its pilotoCollection field has a non-nullable codBase field.");
            }
            if (illegalOrphanMessages != null) {
                throw new IllegalOrphanException(illegalOrphanMessages);
            }
            em.remove(base);
            em.getTransaction().commit();
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    public List<Base> findBaseEntities() {
        return findBaseEntities(true, -1, -1);
    }

    public List<Base> findBaseEntities(int maxResults, int firstResult) {
        return findBaseEntities(false, maxResults, firstResult);
    }

    private List<Base> findBaseEntities(boolean all, int maxResults, int firstResult) {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            cq.select(cq.from(Base.class));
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

    public Base findBase(Integer id) {
        EntityManager em = getEntityManager();
        try {
            return em.find(Base.class, id);
        } finally {
            em.close();
        }
    }

    public int getBaseCount() {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            Root<Base> rt = cq.from(Base.class);
            cq.select(em.getCriteriaBuilder().count(rt));
            Query q = em.createQuery(cq);
            return ((Long) q.getSingleResult()).intValue();
        } finally {
            em.close();
        }
    }
    
}
