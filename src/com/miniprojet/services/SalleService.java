package com.miniprojet.services;

import com.miniprojet.entities.Salle;
import java.util.List;
import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

@Stateless
public class SalleService {

    @PersistenceContext(unitName = "StudyPlacePU")
    private EntityManager em;

    public void ajouter(Salle salle) {
        em.persist(salle);
    }

    public void modifier(Salle salle) {
        em.merge(salle);
    }

    public void supprimer(int id) {
        Salle salle = em.find(Salle.class, id);
        if (salle != null) {
            em.remove(salle);
        }
    }

    public List<Salle> lister() {
        return em.createQuery("SELECT s FROM Salle s ORDER BY s.nom", Salle.class).getResultList();
    }
}
